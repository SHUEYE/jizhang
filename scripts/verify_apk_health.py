import os, re, sys, zipfile, struct, xml.etree.ElementTree as ET
from pathlib import Path

project_root = Path(__file__).resolve().parents[1]

if len(sys.argv) != 2:
    raise SystemExit("Usage: python scripts/verify_apk_health.py PATH_TO_APK")
apk_path = sys.argv[1]
proj_main = str(project_root / "app" / "src" / "main")
java_root = os.path.join(proj_main, "java")

# 1. Extract ALL class descriptors from all classes*.dex inside the built APK!
def read_dex_classes(data):
    # DEX header: string_ids_size @ 56, string_ids_off @ 60, type_ids_size @ 64, type_ids_off @ 68, class_defs_size @ 96, class_defs_off @ 100
    string_ids_size, string_ids_off, type_ids_size, type_ids_off = struct.unpack_from("<IIII", data, 56)
    class_defs_size, class_defs_off = struct.unpack_from("<II", data, 96)
    def read_uleb128(off):
        res, shift = 0, 0
        while True:
            b = data[off]; off += 1
            res |= (b & 0x7f) << shift
            if not (b & 0x80): break
            shift += 7
        return res, off
    def get_string(idx):
        str_off = struct.unpack_from("<I", data, string_ids_off + idx * 4)[0]
        _, off = read_uleb128(str_off)
        end = data.index(b"\x00", off)
        return data[off:end].decode("utf-8", errors="ignore")
    classes = set()
    for i in range(class_defs_size):
        type_idx = struct.unpack_from("<I", data, class_defs_off + i * 32)[0]
        desc_idx = struct.unpack_from("<I", data, type_ids_off + type_idx * 4)[0]
        desc = get_string(desc_idx)
        if desc.startswith("L") and desc.endswith(";"):
            classes.add(desc[1:-1].replace("/", "."))
    return classes

dex_classes = set()
with zipfile.ZipFile(apk_path, "r") as zf:
    for name in zf.namelist():
        if name.startswith("classes") and name.endswith(".dex"):
            dex_classes |= read_dex_classes(zf.read(name))
print(f"1. Total classes in built APK DEX: {len(dex_classes)}")

# 2. Check EVERY component in AndroidManifest.xml against actual DEX classes!
manifest_tree = ET.parse(os.path.join(proj_main, "AndroidManifest.xml"))
ns = "{http://schemas.android.com/apk/res/android}"
missing_manifest = []
checked_manifest = 0
for tag in ("application", "activity", "service", "receiver", "provider"):
    for elem in manifest_tree.iter(tag):
        name = elem.attrib.get(ns + "name", "")
        if not name: continue
        cls = ("com.ledger.jz" + name) if name.startswith(".") else name
        checked_manifest += 1
        if cls not in dex_classes:
            missing_manifest.append((tag, cls))
print(f"2. Manifest components checked: {checked_manifest}, MISSING from DEX: {len(missing_manifest)}")
for t, c in missing_manifest:
    print(f"   MISSING MANIFEST {t}: {c}")

# 3. Check EVERY custom View / fragment class in res/layout/*.xml and res/menu/*.xml against actual DEX classes!
layout_dir = os.path.join(proj_main, "res", "layout")
missing_views = {}
checked_views = set()
for fn in sorted(os.listdir(layout_dir)):
    if not fn.endswith(".xml"): continue
    p = os.path.join(layout_dir, fn)
    try:
        tree = ET.parse(p)
    except Exception as e:
        print(f"   XML PARSE ERROR in {fn}: {e}")
        continue
    for elem in tree.iter():
        tag = elem.tag
        if "." in tag and not tag.startswith(("android.",)):
            checked_views.add(tag)
            if tag not in dex_classes:
                missing_views.setdefault(tag, []).append(fn)
        # also check app:layout_behavior or android:name on fragment
        for k, v in elem.attrib.items():
            if k.endswith("}name") and "." in v and elem.tag in ("fragment", "androidx.fragment.app.FragmentContainerView"):
                checked_views.add(v)
                if v not in dex_classes:
                    missing_views.setdefault(v, []).append(fn)
print(f"3. Custom View/Fragment classes in res/layout/*.xml checked: {len(checked_views)}, MISSING from DEX: {len(missing_views)}")
for cls, fns in sorted(missing_views.items()):
    print(f"   MISSING VIEW {cls} (used in {fns[:5]})")

# 4. Check ANY remaining hardcoded 0x7f / 213xxxxxxx resource IDs in app/src/main/java!
stale_hits = []
for dp, _, fns in os.walk(java_root):
    for fn in fns:
        if not fn.endswith(".java"): continue
        p = os.path.join(dp, fn)
        s = open(p, encoding="utf-8", errors="ignore").read()
        c_hex = len(re.findall(r"0x7f[0-9a-fA-F]{6}", s))
        c_dec = len(re.findall(r"\b213[01]\d{6}\b", s))
        if c_hex + c_dec > 0:
            stale_hits.append((os.path.relpath(p, java_root), c_hex, c_dec))
print(f"4. Files with remaining hardcoded 0x7f/213xxxxxxx IDs: {len(stale_hits)}")
for rel, ch, cd in stale_hits:
    print(f"   STALE R-ID: {rel} (hex={ch}, dec={cd})")

# 5. Check all res/xml/*.xml and res/menu/*.xml parse cleanly
for sub in ("xml", "menu", "drawable", "color"):
    sd = os.path.join(proj_main, "res", sub)
    if not os.path.isdir(sd): continue
    bad = 0
    for fn in os.listdir(sd):
        if not fn.endswith(".xml"): continue
        try:
            ET.parse(os.path.join(sd, fn))
        except Exception as e:
            bad += 1
            print(f"   BAD XML {sub}/{fn}: {e}")
    print(f"5. res/{sub} XML check: {bad} errors")
