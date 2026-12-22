#!/usr/bin/env python3
"""Faz 1: PubMed E-utilities + Europe PMC tam metin toplama (≥30 hedef)."""
import hashlib, json, os, time, urllib.parse, urllib.request, xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path.home()/".hermes/rabbit_hole/enneagram_dataset"
OUT = ROOT/"papers"; OUT.mkdir(parents=True, exist_ok=True)
QUERIES = [
    ("enneagram", "enneagram"), ("RHETI", "RHETI OR Revised NEO"), ("CBQ Rothbart", "Child Behavior Questionnaire Rothbart"),
    ("TCI Cloninger", "Temperament Character Inventory Cloninger"), ("NYLS temperament", "New York Longitudinal Study temperament"),
    ("enneagram personality", "enneagram personality"), ("temperament children", "temperament children questionnaire"),
]
def get(url, timeout=30):
    req = urllib.request.Request(url, headers={"User-Agent": "enneagram-dataset/1.0"})
    with urllib.request.urlopen(req, timeout=timeout) as r: return r.read()
def sha(b): return hashlib.sha256(b).hexdigest()

manifest = []
seen = set()
for label, q in QUERIES:
    url = "https://eutils.ncbi.nlm.nih.gov/entrez/eutils/esearch.fcgi?db=pubmed&retmax=15&retmode=json&term=" + urllib.parse.quote(q)
    try: data = json.loads(get(url))
    except Exception as e: print(label, "esearch fail", e); continue
    ids = data.get("esearchresult", {}).get("idlist", [])
    for pid in ids:
        if pid in seen: continue
        seen.add(pid)
        try:
            xml = get(f"https://eutils.ncbi.nlm.nih.gov/entrez/eutils/efetch.fcgi?db=pubmed&id={pid}&retmode=xml")
            root = ET.fromstring(xml); art = root.find(".//PubmedArticle")
            if art is None: continue
            title = "".join(art.findtext(".//ArticleTitle", default="").split())
            pmc = art.findtext(".//ELocationID[@EIdType='pmc']", default="")
            f = OUT/f"{pid}.xml"; f.write_bytes(xml)
            manifest.append({"pmid": pid, "title": title, "pmc": pmc, "file": f.name,
                             "sha256": sha(xml), "bytes": len(xml), "query": label,
                             "fulltext_url": f"https://www.ncbi.nlm.nih.gov/pmc/articles/{pmc}/" if pmc else f"https://pubmed.ncbi.nlm.nih.gov/{pid}/",
                             "license": "CC-BY" if pmc else "paywall/abstract-only"})
            print(pid, title[:80])
        except Exception as e: print(pid, "fail", e)
    time.sleep(0.4)
# Europe PMC ek: PMC tam metin XML
try:
    url = "https://www.ebi.ac.uk/europepmc/webservices/rest/search?query=enneagram&format=json&pageSize=10&resultType=core"
    data = json.loads(get(url))
    for r in data.get("resultList", {}).get("result", []):
        pmcid = r.get("pmcid")
        if pmcid:
            try:
                xml = get(f"https://www.ebi.ac.uk/europepmc/webservices/rest/{pmcid}/fullTextXML")
                f = OUT/f"{pmcid}.xml"; f.write_bytes(xml)
                manifest.append({"pmid": r.get("pmid",""), "title": r.get("title",""), "pmc": pmcid,
                                 "file": f.name, "sha256": sha(xml), "bytes": len(xml),
                                 "query": "europepmc", "fulltext_url": f"https://europepmc.org/articles/{pmcid}",
                                 "license": "CC-BY"})
            except Exception as e: print(pmcid, e)
except Exception as e: print("europepmc", e)
(ROOT/"manifest.json").write_text(json.dumps(manifest, ensure_ascii=False, indent=2))
print(f"TOPLAM: {len(manifest)} kayıt, {len(list(OUT.glob('*.xml')))} dosya")
