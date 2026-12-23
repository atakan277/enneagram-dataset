#!/usr/bin/env python3
"""Enneagram dataset — deterministik analiz hattı (2026-12-23).
Çıktılar: results/analysis/*.csv + SUMMARY.json. Tüm sayılar bu betikten gelir.
"""
import json, csv, math
from pathlib import Path
import numpy as np
import pandas as pd
from scipy import stats

ROOT = Path(__file__).resolve().parents[2]
JC = ROOT / "datasets/jobcannon-psychometric-dataset"
OUT = ROOT / "results/analysis"
OUT.mkdir(exist_ok=True)
summary = {}

# ---------- A1: tip yayılımı uniformite χ² + locale etkisi ----------
en = pd.read_csv(JC / "enneagram.csv")
obs = en["top_result"].value_counts().sort_index()
n = int(obs.sum())
exp = n / 9
chi2 = float(((obs - exp) ** 2 / exp).sum())
df = 8
p = float(stats.chi2.sf(chi2, df))
cramers_v = math.sqrt(chi2 / (n * (min(9, 9) - 1)))
a1 = {"N": n, "chi2": round(chi2, 1), "df": df, "p": p, "cramers_v": round(cramers_v, 3),
      "counts": {int(k): int(v) for k, v in obs.items()},
      "share_pct": {int(k): round(100 * v / n, 1) for k, v in obs.items()}}
en_locale = en.assign(grp=np.where(en["locale"] == "en", "en", "non_en"))
ct = pd.crosstab(en_locale["grp"], en_locale["top_result"])
chi2_l, p_l, dof_l, _ = stats.chi2_contingency(ct)
a1["locale_chi2"] = {"chi2": round(float(chi2_l), 1), "df": int(dof_l), "p": float(p_l),
                     "n_en": int((en_locale.grp == "en").sum()), "n_non_en": int((en_locale.grp != "en").sum())}
summary["A1_type_prevalence"] = a1
pd.DataFrame({"type": obs.index, "n": obs.values, "share_pct": (100 * obs / n).round(1)}).to_csv(OUT / "A1_type_distribution.csv", index=False)

# ---------- A2: ayırt edicilik — her tip için score_k|top=k vs diğer, Welch t + d, Holm ----------
rows = []
for k in range(1, 10):
    s = en[f"score_{k}"].astype(float)
    top = en["top_result"] == k
    a, b = s[top], s[~top]
    t, p_t = stats.ttest_ind(a, b, equal_var=False)
    na, nb = len(a), len(b)
    sp = math.sqrt(((na - 1) * a.var(ddof=1) + (nb - 1) * b.var(ddof=1)) / (na + nb - 2))
    d = float((a.mean() - b.mean()) / sp)
    rows.append({"type": k, "n_top": na, "n_other": nb, "mean_top": round(a.mean(), 1),
                 "mean_other": round(b.mean(), 1), "t": round(float(t), 1), "p_raw": float(p_t), "d": round(d, 2)})
a2 = pd.DataFrame(rows)
# Holm düzeltmesi (9 test)
order = a2["p_raw"].sort_values().index.tolist()
holm = {}
m = len(order)
for i, idx in enumerate(order):
    holm[idx] = min(1.0, a2.loc[idx, "p_raw"] * (m - i))
a2["p_holm"] = [round(holm[i], 6) for i in a2.index]
a2.to_csv(OUT / "A2_discriminant_validity.csv", index=False)
summary["A2_discriminant"] = {"n_tests": 9, "holm_alpha_0.05_significant": int((a2.p_holm < 0.05).sum()),
                              "d_min": float(a2.d.min()), "d_max": float(a2.d.max()),
                              "weakest_type": int(a2.loc[a2.d.idxmin(), "type"]),
                              "strongest_type": int(a2.loc[a2.d.idxmax(), "type"])}

# ---------- A3: madde→tip eşlemesi (point-biserial) + Cronbach alpha ----------
qcols = [f"q{i}" for i in range(1, 37)]
Q = en[qcols].apply(pd.to_numeric, errors="coerce")
assign = {}
pb = {}
for qc in qcols:
    best_k, best_r = None, 0.0
    for k in range(1, 10):
        r = float(np.corrcoef(Q[qc].fillna(0), (en["top_result"] == k).astype(float))[0, 1])
        if abs(r) > abs(best_r):
            best_k, best_r = k, r
    assign[qc] = best_k
    pb[qc] = round(best_r, 3)
blocks = {k: [q for q in qcols if assign[q] == k] for k in range(1, 10)}
def cronbach(items):
    X = Q[items].fillna(0).values.astype(float)
    k = X.shape[1]
    iv = X.var(axis=0, ddof=1)
    tv = X.sum(axis=1).var(ddof=1)
    return float(k / (k - 1) * (1 - iv.sum() / tv))
alphas = {k: round(cronbach(v), 3) for k, v in blocks.items()}
summary["A3_item_mapping"] = {"items": 36, "block_sizes": {k: len(v) for k, v in blocks.items()},
                              "cronbach_alpha": alphas,
                              "alpha_mean": round(float(np.mean(list(alphas.values()))), 3),
                              "point_biserial_range": [min(pb.values()), max(pb.values())],
                              "assignment": assign}
pd.DataFrame({"item": list(assign.keys()), "assigned_type": list(assign.values()), "point_biserial_r": list(pb.values())}).to_csv(OUT / "A3_item_mapping.csv", index=False)

# ---------- A4: RHETI madme bankası denetimi ----------
rq = pd.read_csv(ROOT / "datasets/rheti-python/questions.csv")
vc = rq["value"].value_counts()
chi2_r, p_r = stats.chisquare(vc.values)
dof_r = len(vc) - 1
a4 = {"items": len(rq), "questions": int(rq['question'].nunique()), "letters": {k: int(v) for k, v in vc.items()},
      "chi2_uniform": round(float(chi2_r), 1), "df": int(dof_r), "p": float(p_r),
      "max_letter": str(vc.idxmax()), "min_letter": str(vc.idxmin())}
summary["A4_rheti_bank"] = a4
vc.to_csv(OUT / "A4_rheti_letters.csv")

# ---------- A5: BIG5 beş-faktör yapısı (PCA, korelasyon matrisi) ----------
b5 = pd.read_csv(ROOT / "datasets/openpsychometrics/BIG5/data.csv", sep=None, engine="python")
item_cols = [c for c in b5.columns if c[0] in "ENACO" and c[1:].isdigit()]
X = b5[item_cols].apply(pd.to_numeric, errors="coerce").dropna()
Z = ((X - X.mean()) / X.std()).values
C = np.corrcoef(Z, rowvar=False)
eig, evec = np.linalg.eigh(C)
order = np.argsort(eig)[::-1]
eig, evec = eig[order], evec[:, order]
vre = eig / len(item_cols)
blocks5 = {L: [c for c in item_cols if c[0] == L] for L in "ENACO"}
align = {}
for i in range(5):
    loads = {L: float(np.mean(np.abs(evec[[item_cols.index(c) for c in cols], i]))) for L, cols in blocks5.items()}
    align[f"PC{i+1}"] = {"top_block": max(loads, key=loads.get), "mean_abs_loading": {k: round(v, 3) for k, v in loads.items()}}
a5 = {"N": int(len(X)), "items": len(item_cols), "var_explained_pc1_5": [round(float(v), 3) for v in vre[:5]],
      "cumulative_pc1_5": round(float(vre[:5].sum()), 3), "block_alignment": align}
summary["A5_big5_pca"] = a5

# ---------- A6: literatür-pratik boşluğu ----------
tm = pd.read_csv(ROOT / "results/type_mentions_full.csv")
lit = dict(zip(tm.iloc[:, 0], tm.iloc[:, 1]))
prac = {f"type{k}": a1["counts"][k] for k in range(1, 10)}
# literatür adlarını tip numarasına eşle (type_mentions_full.csv satır adları 'Type N' ya da isim)
name2num = {"Reformer/Reformist": 1, "Helper": 2, "Achiever": 3, "Individualist/Romantic": 4,
            "Observer/Investigator": 5, "Loyalist/Skeptic": 6, "Enthusiast": 7, "Challenger": 8,
            "Peacemaker/Mediator": 9}
lit_num = {}
for name, cnt in lit.items():
    for nm, num in name2num.items():
        if nm.lower() in str(name).lower():
            lit_num[num] = int(cnt)
if len(lit_num) == 9:
    rho, p_rho = stats.spearmanr([lit_num[k] for k in range(1, 10)], [prac[f"type{k}"] for k in range(1, 10)])
    ratio = {k: round(prac[f"type{k}"] / (n / 9), 2) for k in range(1, 10)}
    summary["A6_lit_practice_gap"] = {"spearman_rho": round(float(rho), 3), "p": float(p_rho),
                                      "lit_counts": lit_num, "practice_share_vs_uniform": ratio,
                                      "over_represented_in_practice": [k for k in ratio if ratio[k] > 1.2],
                                      "under_represented_in_practice": [k for k in ratio if ratio[k] < 0.8]}
else:
    summary["A6_lit_practice_gap"] = {"error": f"lit_num eksik: {len(lit_num)}", "lit_raw": lit}

(OUT / "SUMMARY.json").write_text(json.dumps(summary, indent=2, ensure_ascii=False))
print(json.dumps(summary, indent=2, ensure_ascii=False)[:3000])