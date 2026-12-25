#!/usr/bin/env python3
"""Generates the Kotlin data files for ModelReliabilityAtlas from the source CSV.

Source: docs/vehicle-reliability-atlas/Butun_Masinlar_Baza.csv (Azerbaijani, UTF-8 with BOM).
Run from the repository root:  python3 tools/reliability-atlas/generate_atlas.py
"""
import csv
import re
import unicodedata
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
CSV_PATH = ROOT / "docs/vehicle-reliability-atlas/Butun_Masinlar_Baza.csv"
OUT_DIR = ROOT / "app/src/main/java/com/nibrascode/araba/data/catalog"

RISK = {"Aşağı": "LOW", "Orta": "MODERATE", "Yüksək": "HIGH", "Kritik": "CRITICAL"}

# Manual key overrides where the free-text model column does not map 1:1 to catalog model names.
MODEL_KEY_OVERRIDES = {
    35: ["qx60", "q50", "fx", "qx70"],
    36: ["mazda3", "mazda6", "cx5", "cx9"],
    37: ["pajero", "outlander", "lancer"],
    54: ["charger", "challenger", "durango", "300", "300c", "ram1500"],
    58: ["rangerover", "velar", "evoque", "discovery"],
    60: ["megane", "duster", "logan", "fluence"],
    62: ["tipo", "egea", "doblo", "giulia", "stelvio"],
    63: ["qinplus", "destroyer05", "chazor", "songplus"],
    67: ["jolion", "h6", "f7", "dargo"],
    68: ["nivalegend", "niva", "2121", "21214", "vesta", "granta", "priora"],
    78: ["aclass", "cla", "vito", "vclass", "gl", "gls", "gclass"],
    80: ["transporter", "t5", "t6", "arteon"],
    92: ["cooper", "hatch", "xf", "fpace"],
    94: ["t2", "traveller", "dashing", "x70", "c5", "omodac5"],
    95: ["001", "x", "l7", "l9"],
    98: ["sunny", "versa", "almera"],
    99: ["fortuner"],
    100: ["landcruiser300", "lc300", "prado250", "j300", "j250"],
    101: ["creta", "ix25", "venue", "bayon"],
    102: ["seltos", "stonic", "pegas"],
    103: ["mg5", "mgzs", "mghs", "mggt", "zs", "hs", "gt"],
    104: ["l200", "triton", "asx", "eclipsecross"],
    105: ["territory", "broncosport", "maverick"],
    106: ["gs3", "emzoom", "gs4", "gs8", "empow"],
    107: ["clio", "captur", "koleos"],
}
MAKE_KEY_EXTRA = {
    54: ["ram"],
    94: ["chery"],
    103: ["mg", "saic"],
    106: ["gac", "trumpchi"],
}


def norm(s: str) -> str:
    s = unicodedata.normalize("NFKD", s.lower())
    s = "".join(c for c in s if not unicodedata.combining(c))
    return re.sub(r"[^a-z0-9]", "", s)


def make_keys(i, mk):
    keys = {norm(p) for p in re.split(r"[/()]", mk) if norm(p)}
    keys.update(MAKE_KEY_EXTRA.get(i, []))
    return sorted(keys)


def model_keys(i, mk, md):
    if i in MODEL_KEY_OVERRIDES:
        return MODEL_KEY_OVERRIDES[i]
    make_words = {norm(p) for p in re.split(r"[/()]", mk) if norm(p)} | {
        "alfa", "romeo", "mini", "citroen", "peugeot", "fiat", "seat", "cupra", "dacia",
        "jaguar", "jetour", "omoda", "zeekr", "li", "auto", "skoda",
    }
    out = []
    for chunk in re.split(r"[/;&]", md):
        inner = re.findall(r"\(([^)]*)\)", chunk)
        base = re.sub(r"\([^)]*\)", "", chunk)
        for c in [base] + [x for x in inner if norm(x) not in {"klassik", "kl"}]:
            words = c.strip().split()
            while len(words) > 1 and norm(words[0]) in make_words:
                words = words[1:]
            k = norm(" ".join(words))
            if k and k not in out:
                out.append(k)
    return out


YEAR_RANGE = re.compile(r"((?:19[89]|20[0-3])\d)\s*(?:[–-]\s*((?:19[89]|20[0-3])\d)|(\+))?")


def year_ranges(text, cap=2026):
    ranges = []
    for m in YEAR_RANGE.finditer(text):
        start = int(m.group(1))
        end = int(m.group(2)) if m.group(2) else (cap if m.group(3) else start)
        if end < start:
            continue
        r = (start, end)
        if r not in ranges:
            ranges.append(r)
    return ranges


def kstr(s: str) -> str:
    s = " ".join(s.split())
    s = s.replace("\\", "\\\\").replace('"', '\\"').replace("$", "\\$")
    return '"' + s + '"'


def klist(items):
    return "listOf(" + ", ".join(kstr(x) for x in items) + ")"


def kranges(rs):
    return "listOf(" + ", ".join(f"{a}..{b}" for a, b in rs) + ")"


def entry(i, r):
    yrs = year_ranges(r["İllər"])
    y0, y1 = yrs[0]
    f = [
        ("region", kstr(r["Region"])),
        ("make", kstr(r["Marka"])),
        ("model", kstr(r["Model"])),
        ("generation", kstr(r["Nəsil / Kuzov"])),
        ("years", f"{y0}..{y1}"),
        ("risk", "AtlasRiskLevel." + RISK[r["Risk"].strip()]),
        ("makeKeys", klist(make_keys(i, r["Marka"]))),
        ("modelKeys", klist(model_keys(i, r["Marka"], r["Model"]))),
        ("drivetrain", kstr(r["Ötürücü (Çəkən Ox)"])),
        ("engineLayout", kstr(r["Motor Quruluşu"])),
        ("avoidYears", kstr(r["Qaçınılmalı İllər"])),
        ("avoidYearRanges", kranges(year_ranges(r["Qaçınılmalı İllər"]))),
        ("recommendedYears", kstr(r["Tövsiyə Olunan İllər"])),
        ("recommendedYearRanges", kranges(year_ranges(r["Tövsiyə Olunan İllər"]))),
        ("riskyUnits", kstr(r["Riskli Aqreqatlar"])),
        ("knownIssues", kstr(r["Buraxılışlara Görə Sorunlar"])),
        ("weakPoints", kstr(r["Zəif Nöqtələr"])),
        ("marketDifferences", kstr(r["Nəsil və Bazar Fərqləri"])),
        ("solutions", kstr(r["Həll Yolları"])),
        ("buyingChecks", kstr(r["Alarkən Diqqət Edilməli Məqamlar"])),
    ]
    body = "\n".join(f"      {k} = {v}," for k, v in f)
    return f"    ModelReliabilityAtlasEntry(\n{body}\n    ),"


def main():
    rows = list(csv.DictReader(open(CSV_PATH, encoding="utf-8-sig")))
    parts = [(1, 0, 36), (2, 36, 72), (3, 72, len(rows))]
    for n, a, b in parts:
        entries = "\n".join(entry(i, rows[i]) for i in range(a, b))
        src = f"""package com.nibrascode.araba.data.catalog

// GENERATED by tools/reliability-atlas/generate_atlas.py from
// docs/vehicle-reliability-atlas/Butun_Masinlar_Baza.csv — do not edit by hand.

internal object ModelReliabilityAtlasDataPart{n} {{
  val entries: List<ModelReliabilityAtlasEntry> = listOf(
{entries}
  )
}}
"""
        (OUT_DIR / f"ModelReliabilityAtlasDataPart{n}.kt").write_text(src, encoding="utf-8")
    print(f"generated {len(rows)} entries")


if __name__ == "__main__":
    main()
