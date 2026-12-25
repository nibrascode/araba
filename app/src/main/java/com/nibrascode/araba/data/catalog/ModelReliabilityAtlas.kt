package com.nibrascode.araba.data.catalog

import com.nibrascode.araba.core.model.AppLanguage
import java.text.Normalizer

enum class AtlasRiskLevel {
  LOW,
  MODERATE,
  HIGH,
  CRITICAL,
}

enum class AtlasYearVerdict {
  AVOID,
  RECOMMENDED,
  NEUTRAL,
}

/**
 * One make/model/generation group of the vehicle reliability atlas
 * (source: docs/vehicle-reliability-atlas). Narrative fields are in Azerbaijani, the source language;
 * engine/gearbox codes and year ranges are language-neutral.
 */
data class ModelReliabilityAtlasEntry(
  val region: String,
  val make: String,
  val model: String,
  val generation: String,
  val years: IntRange,
  val risk: AtlasRiskLevel,
  val makeKeys: List<String>,
  val modelKeys: List<String>,
  val drivetrain: String,
  val engineLayout: String,
  val avoidYears: String,
  val avoidYearRanges: List<IntRange>,
  val recommendedYears: String,
  val recommendedYearRanges: List<IntRange>,
  val riskyUnits: String,
  val knownIssues: String,
  val weakPoints: String,
  val marketDifferences: String,
  val solutions: String,
  val buyingChecks: String,
)

/**
 * Offline reliability atlas: 98 model/generation groups (1996–2026) with years to avoid,
 * recommended years, risky engines/gearboxes, weak points, fixes and pre-purchase checks.
 */
object ModelReliabilityAtlas {

  val entries: List<ModelReliabilityAtlasEntry> by lazy {
    ModelReliabilityAtlasDataPart1.entries +
      ModelReliabilityAtlasDataPart2.entries +
      ModelReliabilityAtlasDataPart3.entries
  }

  private val AZ_LETTERS = Regex("[əşçğıöüƏŞÇĞİÖÜ]")
  private val PARENTHESES = Regex("\\s*\\(([^()]*)\\)")

  /** Common Azerbaijani technical words left in codes/years text, shown in English elsewhere. */
  private val TECH_GLOSSARY: List<Pair<Regex, String>> = listOf(
    "restaylinq" to "facelift",
    "atmosferik" to "NA",
    "avtomat" to "automatic",
    "mexanika" to "manual",
    "dizel" to "diesel",
    "benzin" to "petrol",
    "yoxdur" to "none",
    "hibrid" to "hybrid",
    "batareya" to "battery",
    "mufta" to "clutch",
    "quru" to "dry",
    "silindr" to "cylinder",
    "forsunka" to "injector",
    "nasosu" to "pump",
    "nasos" to "pump",
    "pompa" to "pump",
    "klapan" to "valve",
    "zadir" to "cylinder scoring",
    "kritik" to "critical",
    "riski" to "risk",
    "soyutma" to "cooling",
    "razdatka" to "transfer case",
    "katalizator" to "catalyst",
    "elektronika" to "electronics",
    "elektrik" to "electric",
    "prosessor" to "processor",
    "baraban" to "drum",
    "arxa" to "rear",
    "daxili" to "internal",
    "istilik" to "heat",
    "soyuducusuz" to "without cooler",
    "vakuum" to "vacuum",
    "motoru" to "motor",
    "klassik" to "classic",
  ).map { (az, en) -> Regex("\\b" + az + "\\b", RegexOption.IGNORE_CASE) to en }

  fun normalizeKey(raw: String): String =
    Normalizer.normalize(raw.lowercase(), Normalizer.Form.NFD)
      .replace(Regex("\\p{M}+"), "")
      .replace("ı", "i")
      .replace(Regex("[^a-z0-9]"), "")

  private fun modelMatches(modelRaw: String, keys: List<String>): Boolean {
    val parts = (modelRaw.split('/', ';') + modelRaw)
      .map { normalizeKey(it) }
      .filter { it.isNotEmpty() }
      .distinct()
    return parts.any { part ->
      keys.any { key ->
        part == key || (part.startsWith(key) && !part[key.length].isDigit())
      }
    }
  }

  /** Atlas groups matching the vehicle, most specific (narrowest year span) first. */
  fun find(make: String, model: String, year: Int? = null): List<ModelReliabilityAtlasEntry> {
    val mk = normalizeKey(make)
    if (mk.isEmpty() || model.isBlank()) return emptyList()
    return entries
      .filter { e -> e.makeKeys.any { it in mk } }
      .filter { e -> modelMatches(model, e.modelKeys) }
      .filter { e -> year == null || year in e.years }
      .sortedBy { it.years.last - it.years.first }
  }

  val regions: List<String> by lazy { entries.map { it.region }.distinct() }

  private val QUERY_YEAR_REGEX = Regex("\\b(199\\d|20[0-2]\\d)\\b")

  fun extractYearFromQuery(query: String): Int? =
    QUERY_YEAR_REGEX.find(query)?.groupValues?.get(1)?.toIntOrNull()

  fun regionLabel(region: String, lang: AppLanguage): String = when (lang) {
    AppLanguage.AZERBAIJANI -> region
    AppLanguage.TURKISH -> when (region) {
      "Alman Markaları" -> "Alman Markaları"
      "Yapon Markaları" -> "Japon Markaları"
      "Koreya Markaları" -> "Kore Markaları"
      "Amerika Markaları" -> "Amerikan Markaları"
      "Avropa Markaları" -> "Avrupa Markaları"
      "Çin və MDB Markaları" -> "Çin ve BDT Markaları"
      else -> region
    }
    AppLanguage.RUSSIAN -> when (region) {
      "Alman Markaları" -> "Немецкие"
      "Yapon Markaları" -> "Японские"
      "Koreya Markaları" -> "Корейские"
      "Amerika Markaları" -> "Американские"
      "Avropa Markaları" -> "Европейские"
      "Çin və MDB Markaları" -> "Китай и СНГ"
      else -> region
    }
    AppLanguage.ARABIC -> when (region) {
      "Alman Markaları" -> "ألمانية"
      "Yapon Markaları" -> "يابانية"
      "Koreya Markaları" -> "كورية"
      "Amerika Markaları" -> "أمريكية"
      "Avropa Markaları" -> "أوروبية"
      "Çin və MDB Markaları" -> "صينية ورابطة الدول"
      else -> region
    }
    else -> when (region) {
      "Alman Markaları" -> "German"
      "Yapon Markaları" -> "Japanese"
      "Koreya Markaları" -> "Korean"
      "Amerika Markaları" -> "American"
      "Avropa Markaları" -> "European"
      "Çin və MDB Markaları" -> "Chinese & CIS"
      else -> region
    }
  }

  /**
   * Filters the reliability atlas by free-text query (make, model, generation, engine/gearbox codes,
   * or a 4-digit year), optional region, and optional risk level.
   */
  fun search(
    query: String = "",
    region: String? = null,
    risk: AtlasRiskLevel? = null,
  ): List<ModelReliabilityAtlasEntry> {
    val trimmed = query.trim()
    val yearFilter = extractYearFromQuery(trimmed)
    val tokens = trimmed
      .replace(QUERY_YEAR_REGEX, " ")
      .lowercase()
      .split(Regex("\\s+"))
      .filter { it.isNotBlank() }

    return entries.filter { e ->
      val regionOk = region == null || e.region == region
      val riskOk = risk == null || e.risk == risk
      val yearOk = yearFilter == null || yearFilter in e.years
      val textOk = if (tokens.isEmpty()) {
        true
      } else {
        val haystack = listOf(
          e.make,
          e.model,
          e.generation,
          e.region,
          e.drivetrain,
          e.engineLayout,
          e.riskyUnits,
          e.weakPoints,
          e.makeKeys.joinToString(" "),
          e.modelKeys.joinToString(" "),
        ).joinToString(" ").lowercase()
        tokens.all { token -> haystack.contains(token) }
      }
      regionOk && riskOk && yearOk && textOk
    }
  }

  fun yearVerdict(entry: ModelReliabilityAtlasEntry, year: Int): AtlasYearVerdict = when {
    entry.avoidYearRanges.any { year in it } -> AtlasYearVerdict.AVOID
    entry.recommendedYearRanges.any { year in it } -> AtlasYearVerdict.RECOMMENDED
    else -> AtlasYearVerdict.NEUTRAL
  }

  /**
   * Strips Azerbaijani-only remarks so the language-neutral codes and years can be shown in other
   * languages; Azerbaijani gets the full source text.
   */
  internal fun neutralText(text: String, lang: AppLanguage): String {
    if (lang == AppLanguage.AZERBAIJANI) return text.trim()
    val withoutAzRemarks = PARENTHESES.replace(text) { m ->
      if (AZ_LETTERS.containsMatchIn(m.groupValues[1])) "" else m.value
    }
    return withoutAzRemarks
      .replace(" və ", " & ")
      .split(',', ';')
      .map { it.trim() }
      .filter { it.isNotEmpty() && !AZ_LETTERS.containsMatchIn(it) }
      .joinToString(", ")
      .let { text -> TECH_GLOSSARY.fold(text) { acc, (rx, en) -> rx.replace(acc, en) } }
      .ifBlank { "—" }
  }

  fun riskLabel(risk: AtlasRiskLevel, lang: AppLanguage): String = when (lang) {
    AppLanguage.AZERBAIJANI -> when (risk) {
      AtlasRiskLevel.LOW -> "aşağı"
      AtlasRiskLevel.MODERATE -> "orta"
      AtlasRiskLevel.HIGH -> "yüksək"
      AtlasRiskLevel.CRITICAL -> "kritik"
    }
    AppLanguage.TURKISH -> when (risk) {
      AtlasRiskLevel.LOW -> "düşük"
      AtlasRiskLevel.MODERATE -> "orta"
      AtlasRiskLevel.HIGH -> "yüksek"
      AtlasRiskLevel.CRITICAL -> "kritik"
    }
    AppLanguage.RUSSIAN -> when (risk) {
      AtlasRiskLevel.LOW -> "низкий"
      AtlasRiskLevel.MODERATE -> "средний"
      AtlasRiskLevel.HIGH -> "высокий"
      AtlasRiskLevel.CRITICAL -> "критический"
    }
    AppLanguage.ARABIC -> when (risk) {
      AtlasRiskLevel.LOW -> "منخفض"
      AtlasRiskLevel.MODERATE -> "متوسط"
      AtlasRiskLevel.HIGH -> "مرتفع"
      AtlasRiskLevel.CRITICAL -> "حرج"
    }
    else -> when (risk) {
      AtlasRiskLevel.LOW -> "low"
      AtlasRiskLevel.MODERATE -> "moderate"
      AtlasRiskLevel.HIGH -> "high"
      AtlasRiskLevel.CRITICAL -> "critical"
    }
  }

  /**
   * Localized advisory lines for a vehicle: (issues, attention checks). Empty when the atlas has no
   * matching generation for the make/model/year.
   */
  fun advisoryNotes(
    make: String,
    model: String,
    year: Int,
    lang: AppLanguage,
  ): Pair<List<String>, List<String>> {
    val entry = find(make, model, year).firstOrNull() ?: return emptyList<String>() to emptyList()
    val gen = neutralText(entry.generation, lang).takeUnless { it == "—" } ?: entry.model
    val avoid = neutralText(entry.avoidYears, lang)
    val rec = neutralText(entry.recommendedYears, lang)
    val units = neutralText(entry.riskyUnits, lang)
    val risk = riskLabel(entry.risk, lang)

    val verdictLine = when (yearVerdict(entry, year)) {
      AtlasYearVerdict.AVOID -> when (lang) {
        AppLanguage.AZERBAIJANI -> "Etibarlılıq atlası ($gen): $year qaçınılmalı illərə düşür — $avoid. Riskli aqreqatlar: $units. Tövsiyə olunan illər: $rec."
        AppLanguage.TURKISH -> "Güvenilirlik atlası ($gen): $year kaçınılması gereken yıllar arasında — $avoid. Riskli üniteler: $units. Önerilen yıllar: $rec."
        AppLanguage.RUSSIAN -> "Атлас надёжности ($gen): $year год входит в годы, которых лучше избегать — $avoid. Рискованные агрегаты: $units. Рекомендуемые годы: $rec."
        AppLanguage.ARABIC -> "أطلس الموثوقية ($gen): سنة $year ضمن السنوات التي يُنصح بتجنبها — $avoid. الوحدات عالية المخاطر: $units. السنوات الموصى بها: $rec."
        else -> "Reliability atlas ($gen): $year falls in the years to avoid — $avoid. Risky units: $units. Recommended years: $rec."
      }
      AtlasYearVerdict.RECOMMENDED -> when (lang) {
        AppLanguage.AZERBAIJANI -> "Etibarlılıq atlası ($gen): $year tövsiyə olunan illərə düşür — $rec. Yenə də bu aqreqatları yoxlayın: $units."
        AppLanguage.TURKISH -> "Güvenilirlik atlası ($gen): $year önerilen yıllar arasında — $rec. Yine de şu üniteleri kontrol edin: $units."
        AppLanguage.RUSSIAN -> "Атлас надёжности ($gen): $year год входит в рекомендуемые — $rec. Всё равно проверьте агрегаты: $units."
        AppLanguage.ARABIC -> "أطلس الموثوقية ($gen): سنة $year ضمن السنوات الموصى بها — $rec. ومع ذلك افحص هذه الوحدات: $units."
        else -> "Reliability atlas ($gen): $year is among the recommended years — $rec. Still check these units: $units."
      }
      AtlasYearVerdict.NEUTRAL -> when (lang) {
        AppLanguage.AZERBAIJANI -> "Etibarlılıq atlası ($gen, risk: $risk): riskli aqreqatlar — $units. Qaçınılmalı illər: $avoid; tövsiyə olunan: $rec."
        AppLanguage.TURKISH -> "Güvenilirlik atlası ($gen, risk: $risk): riskli üniteler — $units. Kaçınılacak yıllar: $avoid; önerilen: $rec."
        AppLanguage.RUSSIAN -> "Атлас надёжности ($gen, риск: $risk): рискованные агрегаты — $units. Годы, которых лучше избегать: $avoid; рекомендуемые: $rec."
        AppLanguage.ARABIC -> "أطلس الموثوقية ($gen، المخاطر: $risk): الوحدات عالية المخاطر — $units. سنوات يُنصح بتجنبها: $avoid؛ الموصى بها: $rec."
        else -> "Reliability atlas ($gen, risk: $risk): risky units — $units. Years to avoid: $avoid; recommended: $rec."
      }
    }

    val issues = buildList {
      add(verdictLine)
      if (lang == AppLanguage.AZERBAIJANI) add("Zəif nöqtələr: " + entry.weakPoints)
    }
    val checks = buildList {
      if (lang == AppLanguage.AZERBAIJANI) {
        add("Alarkən: " + entry.buyingChecks)
        add("Həll yolları: " + entry.solutions)
      }
    }
    return issues to checks
  }
}
