# Avtomobil Tam Texniki Baza və Problemlər Ensiklopediyası (v3 — Genişləndirilmiş)

Bu arxivdə **41 marka / qrup**, **98 model və nəsil qrupu (1996–2026)**, **32 riskli mühərrik/qutu aqreqatı**, **24 bəndlik alış yoxlama siyahısı** və **7 dərin texniki bələdçi** toplanıb.

## Arxivin Tərkibi
1. **`Axtaris_Sistemi_Interaktiv.html`** — Oflayn interaktiv axtarış (Region, Marka, Ötürücü: Ön/Arxa/Tam, Risk, OBD2 və sərbəst mətn axtarışı).
2. **`Butun_Masinlar_Baza.xlsx`** — 4 vərəqli peşəkar Excel bazası (dinamik formullar + qrafik).
3. **`Butun_Masinlar_Baza.csv`** — Bütün modellərin tam cədvəl eksportu (UTF-8-SIG).
4. **`Umumi_Beledci/`** — 7 texniki bələdçi:
   - `01_Alarken_Yoxlama_Siyahisi.md`
   - `02_En_Riskli_Muherrik_ve_Suret_Qutulari.md`
   - `03_Hibrid_ve_Elektromobil_Beledcisi.md`
   - `04_Oturucu_ve_Motor_Qurulusu_Ferqleri.md`
   - `05_OBD2_Xeta_Kodlari_Beledcisi.md`
   - `06_Bazarlar_Uzre_Idxal_Riskleri.md`
   - `07_Texniki_Qulluq_ve_Yag_Teqvimi.md`
5. **`Markalar/`** — 6 regional qovluqda bütün markalar üzrə fərdi texniki dosyelər.

---

## Repo qeydi (Notes for developers)

- `Butun_Masinlar_Baza.csv` is the source for `app/src/main/java/com/nibrascode/araba/data/catalog/ModelReliabilityAtlasDataPart*.kt`.
  After editing the CSV, regenerate with `python3 tools/reliability-atlas/generate_atlas.py`.
- The OBD2 codes from `Umumi_Beledci/05_OBD2_Xeta_Kodlari_Beledcisi.md` that were missing were added to `ObdDtcCatalog`.
- The interactive HTML and the XLSX from the original archive are not committed (they duplicate the CSV/Markdown).
