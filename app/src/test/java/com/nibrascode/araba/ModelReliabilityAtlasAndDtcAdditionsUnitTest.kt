package com.nibrascode.araba

import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.WarningSeverity
import com.nibrascode.araba.data.calculator.ModelAdvisoryEngine
import com.nibrascode.araba.data.calculator.ObdDtcCatalog
import com.nibrascode.araba.data.catalog.AtlasRiskLevel
import com.nibrascode.araba.data.catalog.AtlasYearVerdict
import com.nibrascode.araba.data.catalog.ModelReliabilityAtlas
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ModelReliabilityAtlasAndDtcAdditionsUnitTest {

  private val now = 1_750_000_000_000L

  private fun vehicle(make: String, model: String, year: Int) = Vehicle(
    id = 1L,
    manufacturer = make,
    model = model,
    modelYear = year,
    assemblyCountry = "Japan",
    registrationPlate = "77-AA-001",
    fuelType = FuelType.PETROL,
    transmission = TransmissionType.AUTOMATIC,
    currentOdometerKm = 120_000,
    odometerUpdatedAt = now,
    currency = CurrencyCode.AZN,
    createdAt = now,
    updatedAt = now,
  )

  @Test
  fun atlas_containsAllGenerationGroupsWithValidData() {
    val entries = ModelReliabilityAtlas.entries
    assertEquals(108, entries.size)
    entries.forEach { e ->
      assertTrue(e.make, e.makeKeys.isNotEmpty() && e.modelKeys.isNotEmpty())
      assertTrue(e.model, e.years.first in 1990..2026 && e.years.last in e.years.first..2026)
      assertTrue(e.model, e.avoidYears.isNotBlank() && e.recommendedYears.isNotBlank())
      assertTrue(e.model, e.riskyUnits.isNotBlank() && e.buyingChecks.isNotBlank())
    }
    assertTrue(entries.any { it.risk == AtlasRiskLevel.CRITICAL })
  }

  @Test
  fun atlas_newRegionalAndGlobalModels_andSearch() {
    assertTrue(ModelReliabilityAtlas.find("Nissan", "Sunny", 2018).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Toyota", "Fortuner", 2021).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Toyota", "Land Cruiser 300", 2023).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Hyundai", "Creta", 2020).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Kia", "Seltos", 2023).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("MG", "MG 5", 2023).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Mitsubishi", "L200", 2019).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Ford", "Territory", 2024).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("GAC", "GS8", 2023).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Renault", "Clio", 2021).isNotEmpty())

    val sunnySearch = ModelReliabilityAtlas.search("Sunny 2015")
    assertTrue(sunnySearch.any { it.make == "Nissan" && it.model.contains("Sunny") })
    assertEquals(2015, ModelReliabilityAtlas.extractYearFromQuery("Sunny 2015"))
    assertEquals(6, ModelReliabilityAtlas.regions.size)
    assertEquals("https://m.nibrascode.com/araba/", com.nibrascode.araba.core.i18n.PRIVACY_POLICY_URL)
  }

  @Test
  fun atlas_findsGenerationByMakeModelAndYear() {
    val e90 = ModelReliabilityAtlas.find("BMW", "3 Series", 2008).first()
    assertTrue("E90" in e90.generation)
    assertEquals(AtlasYearVerdict.AVOID, ModelReliabilityAtlas.yearVerdict(e90, 2008))
    assertEquals(AtlasYearVerdict.RECOMMENDED, ModelReliabilityAtlas.yearVerdict(e90, 2012))

    val g20 = ModelReliabilityAtlas.find("BMW", "3 Series", 2022).first()
    assertTrue("G20" in g20.generation)

    assertTrue(ModelReliabilityAtlas.find("Kia", "K5 / Optima", 2016).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Skoda", "Octavia", 2018).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("KGM / SsangYong", "Rexton", 2015).isNotEmpty())
    assertTrue(ModelReliabilityAtlas.find("Mazda", "Mazda3", 2019).isNotEmpty())
    // CX-50 is a different model from CX-5 and must not match by prefix.
    assertTrue(ModelReliabilityAtlas.find("Mazda", "CX-50", 2023).isEmpty())
    assertTrue(ModelReliabilityAtlas.find("Khazar", "SD", 2021).isEmpty())
    assertTrue(ModelReliabilityAtlas.find("BMW", "3 Series", 1985).isEmpty())
  }

  @Test
  fun advisoryEngine_addsLocalizedAtlasYearVerdict() {
    val altima = vehicle("Nissan", "Altima", 2015)
    val en = ModelAdvisoryEngine.analyze(altima, AppLanguage.ENGLISH)
    assertTrue(en.commonIssues.any { "Reliability atlas" in it && "years to avoid" in it })
    assertFalse(en.commonIssues.any { "Reliability atlas" in it && "ə" in it })

    val az = ModelAdvisoryEngine.analyze(altima, AppLanguage.AZERBAIJANI)
    assertTrue(az.commonIssues.any { "Etibarlılıq atlası" in it && "Jatco" in it })
    assertTrue(az.attentionPoints.any { it.startsWith("Alarkən:") })

    for (lang in listOf(AppLanguage.TURKISH, AppLanguage.RUSSIAN, AppLanguage.ARABIC, AppLanguage.GERMAN)) {
      val advisory = ModelAdvisoryEngine.analyze(altima, lang)
      assertTrue(lang.name, advisory.commonIssues.any { "2015" in it && "JF015E" in it })
    }
  }

  @Test
  fun obdCatalog_decodesCodesAddedFromAtlasGuide() {
    val added = listOf(
      "P0011", "P0014", "P0016", "P0017", "P0175", "P0456", "P0520", "P0524",
      "P0776", "P0868", "P0A80", "P2004", "P2015", "P207F", "P20EE",
    )
    for (lang in listOf(AppLanguage.AZERBAIJANI, AppLanguage.TURKISH, AppLanguage.RUSSIAN, AppLanguage.ARABIC, AppLanguage.ENGLISH)) {
      added.forEach { code ->
        val decoded = ObdDtcCatalog.decode(code, lang)
        assertNotNull(code, decoded)
        assertTrue(code, decoded!!.isExactCatalogMatch)
        assertTrue(code, decoded.title.isNotBlank() && decoded.causeSummary.isNotBlank() && decoded.nextAction.isNotBlank())
      }
    }
    assertEquals(WarningSeverity.CRITICAL_STOP, ObdDtcCatalog.decode("P0524", AppLanguage.ENGLISH)!!.severity)
    assertEquals(WarningSeverity.CRITICAL_STOP, ObdDtcCatalog.decode("P0016", AppLanguage.ENGLISH)!!.severity)
  }
}
