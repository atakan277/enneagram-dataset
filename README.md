# Enneagram / Mizaç Veri Seti
Açık erişim tam metinler (PubMed/Europe PMC), dataset kataloğu, Play Store APK REA, YouTube meta/transkript.
Çalıştır: `python3 pipeline/run_all.py` · Test: `python3 -m pytest pipeline/tests/ -q`


## Güncel sayımlar (2026-12-23, v1.0 final)
- papers/: **1.156 kayıt** — 889 OpenAlex + 33 S2 OA PDF + 234 XML (PubMed+EuropePMC); SHA256 spot-check 30/30 temiz
- datasets/catalog.csv: **28 satır** (jobcannon enneagram.csv 4413 + big5/mbti/disc/eq/dark_triad/riasec, RHETI item bank, openpsychometrics BIG5 19720 + 16PF 49160)
- results/type_mentions.csv: 234 XML'de tip geçiş sayımları (Achiever 37 en üst, Reformer/Reformist 25)
- apps/: 4 APK (mobilakademi REA ev_fcfa9c52…, ninepersonalty, techcare24, enneapppro) + COMPARISON.md; XAPK/APK'lar Git LFS'te
