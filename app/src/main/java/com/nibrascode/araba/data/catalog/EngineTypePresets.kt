package com.nibrascode.araba.data.catalog

import com.nibrascode.araba.core.model.FuelType

/**
 * Ready-made engine type choices for the vehicle form (replaces the old free-text field).
 *
 * Stored values are the canonical English names below (readable in AI prompts / backups);
 * the UI shows them through AppStrings.engineTypeLabel(). Model-specific engine variants
 * from the catalog (e.g. "1.5 dCi") are stored as-is. Legacy free-text values stay valid:
 * [normalize] maps well-known old inputs ("benzin", "dizel", "гибрид" ...) to a preset and
 * everything else is kept untouched.
 */
object EngineTypePresets {

  const val PETROL = "Petrol"
  const val TURBO_PETROL = "Turbo petrol"
  const val DIESEL = "Diesel"
  const val HYBRID = "Hybrid"
  const val PLUG_IN_HYBRID = "Plug-in hybrid"
  const val ELECTRIC = "Electric"
  const val PETROL_LPG = "Petrol + LPG"
  const val PETROL_CNG = "Petrol + CNG"

  val presets: List<String> = listOf(
    PETROL, TURBO_PETROL, DIESEL, HYBRID, PLUG_IN_HYBRID, ELECTRIC, PETROL_LPG, PETROL_CNG,
  )

  private val synonyms: Map<String, String> = buildMap {
    fun add(preset: String, vararg words: String) = words.forEach { put(it, preset) }
    add(PETROL, "petrol", "gasoline", "gas", "benzin", "benzinli", "benzín", "бензин", "бензиновый", "بنزين")
    add(TURBO_PETROL, "turbo petrol", "turbo benzin", "turbo", "turbo benzinli", "турбо", "تيربو")
    add(DIESEL, "diesel", "dizel", "dizel motor", "дизель", "дизельный", "ديزل")
    add(HYBRID, "hybrid", "hibrid", "hibrit", "гибрид", "гибридный", "هجين")
    add(PLUG_IN_HYBRID, "plug-in hybrid", "plug in hybrid", "phev", "plug-in hibrid", "şarj olunan hibrid", "подзаряжаемый гибрид", "هجين قابل للشحن")
    add(ELECTRIC, "electric", "ev", "elektrik", "elektrikli", "электро", "электрический", "كهربائي")
    add(PETROL_LPG, "petrol + lpg", "lpg", "qaz", "benzin + qaz", "benzin/qaz", "газ", "бензин + газ", "غاز")
    add(PETROL_CNG, "petrol + cng", "cng", "benzin + cng", "метан", "cng gas")
  }

  /** Returns the preset for a stored/legacy value, or null when it is not a known preset. */
  fun normalize(raw: String): String? {
    val clean = raw.trim().lowercase()
    if (clean.isEmpty()) return null
    return presets.firstOrNull { it.equals(raw.trim(), ignoreCase = true) } ?: synonyms[clean]
  }

  /** Preset that matches a catalog fuel type. */
  fun presetForFuel(fuel: FuelType): String = when (fuel) {
    FuelType.PETROL -> PETROL
    FuelType.DIESEL -> DIESEL
    FuelType.HYBRID -> HYBRID
    FuelType.PLUG_IN_HYBRID -> PLUG_IN_HYBRID
    FuelType.ELECTRIC -> ELECTRIC
  }

  /** The catalog's real engine variants for a model (empty when the catalog does not list any). */
  fun variantsFor(make: String, model: String): List<String> {
    val summary = VehicleCatalog.findModelSpec(make, model)?.engineSummary ?: return emptyList()
    return summary.split(" / ").map { it.trim() }.filter { it.isNotEmpty() }.distinct()
  }

  /**
   * Values offered in the picker, in order: this model's catalog engines, then the generic
   * presets. A saved value that is neither (legacy text) is returned separately by the UI.
   */
  fun optionValues(make: String, model: String): List<String> =
    (variantsFor(make, model) + presets).distinct()

  /** Value to store when a model is picked: its only catalog engine, else a preset from fuel. */
  fun defaultFor(make: String, model: String, current: String, fuel: FuelType): String {
    val variants = variantsFor(make, model)
    val keep = current.trim()
    if (keep.isNotEmpty() && (variants.any { it.equals(keep, true) } || normalize(keep) != null)) {
      return normalize(keep) ?: keep
    }
    return if (variants.size == 1) variants.first() else presetForFuel(fuel)
  }
}
