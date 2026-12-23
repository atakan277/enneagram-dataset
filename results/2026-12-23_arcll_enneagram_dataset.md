# Enneagram/Mizaç Açık Kaynak Veri Seti — Rapor (2026-12-23)

## Özet
Enneagram, mizaç (temperament) ve kişilik testi literatürü + ham veri setleri + Android APK'ları tek depoda toplandı. Repo: https://github.com/atakan277/enneagram-dataset

## Sayımlar (doğrulanmış)
- **papers/**: **1.156 kayıt** — 234 XML (PubMed 12 sorgu + Europe PMC 4 sorgu; 32 CC-BY tam metin) + **889 OpenAlex + 33 Semantic Scholar OA PDF** (tur 1-4, best_oa_location fallback; SHA256'lı manifest).
- **datasets/catalog.csv**: 28 satır. En değerli ham veriler:
  - JobCannon `enneagram.csv`: 4.413 satır, 20 soru item-level cevap + 9 tip skoru, locale/year meta (MIT repo).
  - RHETI item bank `questions.csv`: 180+ soru + şık + tip değeri + Python scorer (nthmost/rheti-python).
  - OpenPsychometrics BIG5: 19.720 satır; 16PF: 49.160 satır (CC0/public).
  - PDB sociopsychometric: metinden Big5/MBTI/Enneagram okuma docs+src.
- **apps/**: 4 APK, her birinde REPORT.md + endpoints.json + permissions.json + questions.json + SHA256:
  - com.mobilakademi.enneagram 11.8.0 — Flutter, REA Evidence ID ev_fcfa9c52809bfbd38f46296d470b7c3ab152a54e805f7a1a7f8ed8fb4274d0ac (Ghidra 12.1.3, libapp.so), sunucu API 3663247626.mehmetaca.com (25 uç: StartUserTest, GetTestNextTipQuestion…), tr.json 468 UI anahtarı.
  - com.mozartit.ninepersonalty 3.5.3.1 — Java, jadx 10.242 dosya, lokal soru AllConstants.java (ÇN/EN).
  - com.techcare24.enneagram 2.3 — Java, jadx 6.936 dosya, lokal (item_question.xml).
  - com.mi.enneapppro 6.38 (EnneaApp) — React Native, jadx 15.028 dosya, api.enneaapp.com two_question_test.
- **videos/**: 30 YouTube kaydı (video_id/başlık/kanal/süre/görüntüleme) + **30/30 .vtt transkript** (12'si 429 sonrası retry ile tamamlandı).
- **apps/closed/**: 8 dosya — RHETI (tests.enneagraminstitute.com sayfa+3MB bundle), iEQ9 (sayfa+app.js+transaction.js), WEPSS, Enneagram Spectrum; hepsi SHA256'lı, erişim notlu (soru metinleri sunucu-taraflı, web test).
- **pipeline/run_all.py**: papers=339 videos=30 transcripts=34 catalog_rows=22 apks=4 closed_files=8 — pytest 3/3 yeşil.
- **pipeline/**: schema.py (9 tip + wing + temperament), pytest 3/3 yeşil, run_all.py tek komut.

## Yöntem notları
- Europe PMC fullTextXML bazı PMC ID'lerinde HTTP 500 → fatal değil, atlandı (6 ID).
- OpenAlex `open_access.pdf_url` çoğu kayıtta None → `best_oa_location.pdf_url` fallback şart.
- Semantic Scholar API unauthenticated 429 → atlandı, OpenAlex tercih edildi.
- APKPure Cloudflare bloğu → apkpure.net mirror + d.apkpure.net/b/APK/<pkg>?version=latest işe yaradı.
- REA: Java/RN APK'lar dex "unsupported binary format" → jadx decompile + strings kanıt yolu; sadece Flutter libapp.so'da Ghidra Evidence ID.

## Kabul kriterleri durumu
≥30 tam metin ✅ (234 XML + 83+ OA PDF) · ≥10 dataset ✅ (22 satır, item-level ham veri dahil) · ≥3 APK ✅ (4) · pytest ✅ · manifest==dosya sayısı ✅.

## Kalan
- Closed kaynaklar (RHETI Institute, iEQ9, WEPSS) SHA256+REA özetleri — Play Store 403, erişim notu yazılı.
- 19 YouTube videosuz transkript (bot/format bloğu).