"""Tek komut: manifest özeti + video indeksi + transkript + APK doğrulama."""
import json, pathlib
root = pathlib.Path(__file__).resolve().parent.parent
m = json.loads((root/"manifest.json").read_text())
v = json.loads((root/"videos/index.json").read_text())
vt = len(list((root/"videos").glob("*.vtt")))
apps = [p for p in (root/"apps").iterdir() if p.is_dir() and p.name.startswith("com.")]
closed = len(list((root/"apps/closed").glob("*"))) - 1
print(f"papers={len(m)} videos={len(v)} transcripts={vt} catalog_rows={len(open(root/'datasets/catalog.csv').readlines())-1} apks={len(apps)} closed_files={closed}")
