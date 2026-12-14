package com.nibrascode.araba

import com.nibrascode.araba.core.i18n.StringsAz
import com.nibrascode.araba.core.i18n.StringsEn
import com.nibrascode.araba.core.i18n.StringsAr
import com.nibrascode.araba.core.i18n.StringsRu
import com.nibrascode.araba.core.i18n.StringsTr
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.data.catalog.EngineTypePresets
import com.nibrascode.araba.data.catalog.VehicleCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductionCountryAndEngineTypeUnitTest {

  @Test
  fun modelOffersOnlyItsProductionCountries() {
    val land = VehicleCatalog.productionCountryOptions("Toyota", "Land Cruiser")
    assertEquals(listOf("Japan"), land)
    val camry = VehicleCatalog.productionCountryOptions("Toyota", "Camry")
    assertTrue("Japan" in camry && "USA" in camry)
    assertFalse("Germany" in camry)
    assertTrue(camry.size < VehicleCatalog.ALL_ASSEMBLY_COUNTRIES.size)
  }

  @Test
  fun neverOffersFullWorldList_forCatalogModels() {
    VehicleCatalog.catalog.forEach { make ->
      make.models.forEach { model ->
        val options = VehicleCatalog.productionCountryOptions(make.manufacturer, model.name)
        assertTrue("${make.manufacturer} ${model.name}", options.isNotEmpty())
        assertTrue("${make.manufacturer} ${model.name}", options.size < VehicleCatalog.ALL_ASSEMBLY_COUNTRIES.size - 10)
      }
    }
  }

  @Test
  fun makeOnlyFallsBackToBrandCountries_andNothingWithoutMake() {
    assertEquals(
      VehicleCatalog.findMakeSpec("Porsche")!!.defaultAssemblyCountries,
      VehicleCatalog.productionCountryOptions("Porsche", ""),
    )
    assertTrue(VehicleCatalog.productionCountryOptions("", "").isEmpty())
  }

  @Test
  fun savedLegacyCountryIsKeptWhenEditing() {
    val options = VehicleCatalog.productionCountryOptions("Toyota", "Land Cruiser", "Germany")
    assertEquals(listOf("Germany", "Japan"), options)
  }

  @Test
  fun engineTypeNormalizesLegacyText() {
    assertEquals(EngineTypePresets.PETROL, EngineTypePresets.normalize("Benzin"))
    assertEquals(EngineTypePresets.DIESEL, EngineTypePresets.normalize(" dizel "))
    assertEquals(EngineTypePresets.HYBRID, EngineTypePresets.normalize("Гибрид"))
    assertEquals(EngineTypePresets.ELECTRIC, EngineTypePresets.normalize("Electric"))
    assertNull(EngineTypePresets.normalize("1.5 dCi"))
    assertNull(EngineTypePresets.normalize(""))
  }

  @Test
  fun engineVariantsComeFromCatalog() {
    val variants = EngineTypePresets.variantsFor("Dacia", "Logan")
    assertTrue(variants.size >= 2)
    assertTrue(variants.first() in EngineTypePresets.optionValues("Dacia", "Logan"))
    assertEquals(
      EngineTypePresets.presets,
      EngineTypePresets.optionValues("Toyota", "Land Cruiser").filter { it in EngineTypePresets.presets },
    )
  }

  @Test
  fun defaultEngineKeepsValidChoiceElseFallsBackToFuelPreset() {
    assertEquals(
      EngineTypePresets.DIESEL,
      EngineTypePresets.defaultFor("Toyota", "Hilux", "Dizel", FuelType.DIESEL),
    )
    assertEquals(
      EngineTypePresets.ELECTRIC,
      EngineTypePresets.defaultFor("Tesla", "Model 3", "", FuelType.ELECTRIC),
    )
    assertEquals(EngineTypePresets.PETROL, EngineTypePresets.defaultFor("Toyota", "Camry", "odd custom", FuelType.PETROL))
  }

  @Test
  fun engineLabelsAreLocalizedInAllCoreLanguages() {
    assertEquals("Petrol", StringsEn.engineTypeLabel("Petrol"))
    assertEquals("Benzin", StringsAz.engineTypeLabel("Petrol"))
    assertEquals("Dizel", StringsTr.engineTypeLabel("diesel"))
    assertEquals("Гибрид", StringsRu.engineTypeLabel("Hybrid"))
    assertEquals("كهربائي", StringsAr.engineTypeLabel("Electric"))
    assertEquals("1.5 dCi", StringsAz.engineTypeLabel("1.5 dCi"))
    EngineTypePresets.presets.forEach { preset ->
      listOf(StringsEn, StringsAz, StringsTr, StringsRu, StringsAr).forEach { s ->
        assertTrue(s.engineTypeLabel(preset).isNotBlank())
      }
    }
  }
}
