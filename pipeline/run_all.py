"""Tek komut: manifest özeti + video indeksi doğrulama."""
import json, pathlib
root = pathlib.Path(__file__).resolve().parent.parent
m = json.loads((root/"manifest.json").read_text())
v = json.loads((root/"videos/index.json").read_text())
print(f"papers={len(m)} videos={len(v)} catalog_rows={len(open(root/'datasets/catalog.csv').readlines())-1}")
