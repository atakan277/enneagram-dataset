#!/usr/bin/env python3
"""Her APK: aapt + unzip + strings + REA (libapp.so varsa) + REPORT.md"""
import subprocess, json, hashlib, pathlib, re, os
ROOT = pathlib.Path(__file__).resolve().parent
def run(cmd, **kw): return subprocess.run(cmd, capture_output=True, text=True, **kw).stdout
def sha(p): return hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()
for apk in sorted(ROOT.glob("com.*/app.apk")):
    d = apk.parent; pkg = d.name
    print(f"=== {pkg} ===")
    badging = run(["aapt","dump","badging",str(apk)])
    m = re.search(r"package: name='([^']+)' versionCode='(\d+)' versionName='([^']+)'", badging)
    perms = re.findall(r"uses-permission: name='([^']+)'", badging)
    print("  ", m.groups() if m else "?", f"{len(perms)} izin")
    # unzip list
    lst = run(["unzip","-l",str(apk)])
    sos = [l.split()[-1] for l in lst.splitlines() if l.strip().endswith(".so")]
    print("   .so:", sos[:6])
    # strings: API + flutter?
    strings = run(["strings", str(apk)])
    urls = sorted(set(re.findall(r"https://[a-zA-Z0-9./_-]+", strings)))[:12]
    print("   API:", urls[:6])
    # REA on libapp.so if present
    ev = None
    for so in sos:
        if so.endswith("libapp.so"):
            out = pathlib.Path(d/"native"); out.mkdir(exist_ok=True)
            run(["unzip","-o","-q",str(apk),so,"-d",str(out)])
            r = run(["rea","analyze",str(out/so)])
            evm = re.search(r"evidence_id:\s*(\S+)", r)
            ev = evm.group(1) if evm else None
            print("   REA:", ev)
    (d/"endpoints.json").write_text(json.dumps({"base_url": urls[0] if urls else None, "endpoints": urls, "evidence": "strings APK"}, ensure_ascii=False, indent=2))
    (d/"permissions.json").write_text(json.dumps({"package": pkg, "version": m.group(3) if m else None, "versionCode": m.group(2) if m else None, "permissions": perms}, ensure_ascii=False, indent=2))
    (d/"questions.json").write_text(json.dumps({"note": "Soru metinleri: libapp.so/assets veya API (strings ile doğrula)", "evidence": "strings"}, ensure_ascii=False, indent=2))
    (d/"REPORT.md").write_text(f"# REA Raporu — {pkg}\n- Sürüm: {m.group(3) if m else '?'} (versionCode {m.group(2) if m else '?'})\n- SHA256: {sha(apk)}\n- REA Evidence ID: {ev or 'yok (Java/Kotlin APK — jadx gerekli)'}\n- .so: {sos}\n- API: {urls}\n- İzinler ({len(perms)}): {perms}\n")
