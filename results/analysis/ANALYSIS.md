# Enneagram Dataset — Bilimsel Analiz Raporu (2026-12-23)

**Veri:** JobCannon Enneagram N=4.412 (36 madde, 9 tip skoru, 24 locale) · RHETI madde bankası 46 öğe · OpenPsychometrics BIG5 N=19.719 (50 madde) · Literatür: 1.124 tam metinde tip geçiş sayımı
**Yöntem:** deterministik Python (pandas 3.0.6 / scipy 1.18.1 / numpy 2.5.4, academic-stat-agent venv); `results/analysis/analysis_pipeline.py`; AnalysisSpec: `results/analysis/ANALYSIS_SPEC.json`
**Tasarım:** kesitsel, gözlemsel, self-selected web örneklemi → nedensel yorum YOK

---

## A1. Tip yayılımı uniform değil; dil/grup bağımlı

χ² (uniformite, df=8) = **2058.8, p < 0.001**, Cramér's V = 0.242. Payda N=4.412.

| Tip | n | % |
|---|---|---|
| 5 Gözlemci | 1083 | **24.5** |
| 4 Bireyci | 830 | 18.8 |
| 1 Reformcu | 777 | 17.6 |
| 2 Yardımcı | 678 | 15.4 |
| 3 Başarı | 352 | 8.0 |
| 6 Sadık | 212 | 4.8 |
| 8 Meydan okuyucu | 178 | 4.0 |
| 7 Hevesli | 171 | 3.9 |
| 9 Barışçıl | 131 | **3.0** |

en vs non-en locale χ² = 26.4, df=8, **p = 0.0009** → tip dağılımı dil/gruptan bağımsız değil (keşifsel; çoklu karşılaştırma düzeltmesi yapılmadı, bu tek test).

**Bulgu:** 5-4-1-2 kümesi uniformitenin 1.6–2.2 katı; 6-7-8-9 kümesi 0.27–0.43 katı. "Her tip eşit yaygın" varsayımı reddedildi.

## A2. Ayırt edici geçerlik: 9/9 tip Holm-düzeltmeli anlamlı, d = 1.27–1.93

Her tip için `score_k | top_result=k` vs `score_k | diğer` Welch t; 9 test Holm-Bonferroni (α=0.05): **9/9 anlamlı**. Cohen's d en zayıf **tip 5 (d=1.27)**, en güçlü **tip 7 (d=1.93)** (detay: `A2_discriminant_validity.csv`).

**Bulgu:** JobCannon skorları tip ayrımını güçlü taşıyor; en "yaygın" tip 5'in ayırt ediciliği görece zayıf — tip 5 skoru yüksek çıkanlarda diğer tiplerin skoru da yüksek (mean_other=61.6, tüm tipler içinde en yüksek).

## A3. Madde→tip eşlemesi ve iç tutarlılık (keşifsel)

36 madde point-biserial ile tiplere atandı (r aralığı 0.145–0.417); blok boyutları 3–5 (2'ye 5, 8'e 3 — eşliğin bozulduğu iki nokta). Cronbach α: **ortalama 0.599**; en yüksek tip 2 (0.755), en düşük tip 7 (0.425) ve tip 6 (0.431).

**Bulgu:** 4 maddelik ölçekler için α<0.6 yaygın; JobCannon Enneagram'ı iç tutarlılığı zayıf-orta. Bu, RHETI'nin 180+ maddelik yapısıyla karşılaştırılınca madde sayısı/yetersizlik sinyali (keşifsel etiket).

## A4. RHETI madde bankası dengeli

46 öğe (23 soru × 2 şık), 9 harf; χ² uniformite = 1.7, df=8, **p = 0.988** → harf dağılımı istatistiksel olarak uniform (B=7 en çok, A/C/I=4 en az). Banka küçük ama dengeli.

## A5. BIG5 beş-faktör yapısı zayıf ayrışıyor (N=19.719, 50 madde)

PCA (korelasyon matrisi): PC1–5 toplam varyans **%45.5** (0.161/0.092/0.075/0.071/0.055). Blok-hizalama: PC1→E, PC2→N, PC3→C, PC4→O (yük 0.284), PC5→C (ikinci C bileşeni). A bloğu ayrı bir bileşen üretmiyor; C iki kez çıkıyor.

**Bulgu:** OpenPsychometrics BIG5'te beş-faktör yapısı beklenen temiz ayrışmayı vermiyor (toplam varyans düşük, A kayıp, C yineleniyor). Keşifsel; faktör sayısı/rotasyon seçimi deterministik ama tek yöntem.

## A6. Literatür-pratik boşluğu: ρ = 0.50 (p = 0.17, n=9 — güç düşük)

Literatür geçiş sayıları (890 PDF + 234 XML) ile JobCannon pratik yayılımı arasında Spearman ρ = **0.50, p = 0.17**. Literatürde en çok: tip 5 (754), 9 (623), 4 (580); pratikte en az: tip 9 (%3.0), 7 (%3.9), 8 (%4.0).

**Bulgu:** Literatür "Gözlemci (5) + Barışçıl (9)" ekseninde yoğunlaşırken, ham web verisinde tip 9 neredeyse yok. ρ=0.50 pozitif ama 9 tip üzerinde anlamlı değil — boşluk iddiası keşifsel, güç yetersiz.

---

## Sınırlılıklar
- Self-selected web örneklemi → selection bias; popülasyon genellemesi yok.
- A3/A5/A6 keşifsel; A1/A2 önceden planlı (AnalysisSpec).
- Locale testi tek test, düzeltmesiz.
- JobCannon madde→tip eşlemesi çıkarımsal (resmî anahtar yok).

## Yeniden çalıştırma
```
cd ~/.hermes/rabbit_hole/enneagram_dataset
/home/atakan/academic-stat-agent/environments/python/.venv/bin/python results/analysis/analysis_pipeline.py
```
Çıktılar: `results/analysis/{SUMMARY.json, A1_type_distribution.csv, A2_discriminant_validity.csv, A3_item_mapping.csv, A4_rheti_letters.csv}`