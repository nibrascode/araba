package com.nibrascode.araba

import com.nibrascode.araba.core.i18n.AppStrings
import com.nibrascode.araba.core.i18n.StringsEn
import com.nibrascode.araba.core.i18n.stringsForLanguage
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.LiveTripState
import com.nibrascode.araba.core.model.LiveTripStatus
import com.nibrascode.araba.core.obd.ObdBluetoothManager
import com.nibrascode.araba.core.obd.ObdLiveTelemetry
import com.nibrascode.araba.ui.carmode.CarModeUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LanguageCompletenessAndObdRobustnessUnitTest {

  @Test
  fun allLanguagesProvideCompleteCoreAndFeatureStrings() {
    AppLanguage.entries.forEach { lang ->
      val s = stringsForLanguage(lang)
      assertTrue("${lang.code} fuelTitle blank", s.fuelTitle.isNotBlank())
      assertTrue("${lang.code} maintTitle blank", s.maintTitle.isNotBlank())
      assertTrue("${lang.code} repairTitle blank", s.repairTitle.isNotBlank())
      assertTrue("${lang.code} tireTitle blank", s.tireTitle.isNotBlank())
      assertTrue("${lang.code} carModeTitle blank", s.carModeTitle.isNotBlank())
      assertTrue("${lang.code} quoteAuditTabTitle blank", s.quoteAuditTabTitle.isNotBlank())
      assertTrue("${lang.code} tireRotationPlannerTitle blank", s.tireRotationPlannerTitle.isNotBlank())
      assertTrue("${lang.code} carModeRpmLabel blank", s.carModeRpmLabel.isNotBlank())
      assertTrue("${lang.code} carModeCoolantLabel blank", s.carModeCoolantLabel.isNotBlank())
      assertTrue("${lang.code} carModeVoltLabel blank", s.carModeVoltLabel.isNotBlank())
      assertTrue("${lang.code} tireRotationAllWheelsLabel blank", s.tireRotationAllWheelsLabel.isNotBlank())
    }

    assertFalse(stringsForLanguage(AppLanguage.GERMAN).carModeTitle == stringsForLanguage(AppLanguage.ENGLISH).carModeTitle)
    assertFalse(stringsForLanguage(AppLanguage.FRENCH).fuelTitle == stringsForLanguage(AppLanguage.ENGLISH).fuelTitle)
    assertFalse(stringsForLanguage(AppLanguage.UKRAINIAN).tireRotationPlannerTitle == stringsForLanguage(AppLanguage.ENGLISH).tireRotationPlannerTitle)
    assertFalse(stringsForLanguage(AppLanguage.JAPANESE).obdTitle == stringsForLanguage(AppLanguage.ENGLISH).obdTitle)
    assertFalse(stringsForLanguage(AppLanguage.AZERBAIJANI).carModeRpmLabel == stringsForLanguage(AppLanguage.ENGLISH).carModeRpmLabel)
  }

  private fun AppStrings.stringValues(): Map<String, String> =
    AppStrings::class.java.methods
      .filter { it.name.startsWith("get") && it.parameterCount == 0 && it.returnType == String::class.java }
      .associate { it.name to (it.invoke(this) as String) }

  private val placeholder = Regex("\\{[a-z]+\\}")

  private fun placeholders(text: String) = placeholder.findAll(text).map { it.value }.sorted().toList()

  private val coreLanguages = setOf(
    AppLanguage.ENGLISH, AppLanguage.AZERBAIJANI, AppLanguage.TURKISH, AppLanguage.RUSSIAN, AppLanguage.ARABIC,
  )

  @Test
  fun everyLanguageTranslatesEveryKeyWithoutEnglishFallback() {
    val english = StringsEn.stringValues()
    assertTrue("expected the full key set, got ${english.size}", english.size >= 1000)
    AppLanguage.entries.filter { it != AppLanguage.ENGLISH }.forEach { language ->
      val strings = stringsForLanguage(language)
      assertFalse("${language.code} falls back to the English object", strings === StringsEn)
      val values = strings.stringValues()
      english.forEach { (key, englishValue) ->
        val value = values.getValue(key)
        assertTrue("${language.code}.$key is blank", value.isNotBlank())
        assertEquals("${language.code}.$key placeholders", placeholders(englishValue), placeholders(value))
      }
      // Brand names, acronyms and cognates may legitimately match English, but not whole screens.
      val identical = english.count { (key, englishValue) ->
        values.getValue(key) == englishValue && englishValue.count { it.isLetter() } >= 4
      }
      assertTrue("${language.code}: $identical strings are still English", identical <= english.size / 10)
    }
  }

  @Test
  fun everyNonCoreLanguageTranslatesEngineTypesAndCountries() {
    val expectedKeys = setOf("Petrol", "Diesel", "Electric", "Other (type manually)", "Engine of this model", "Netherlands")
    val referenceKeys = stringsForLanguage(AppLanguage.GERMAN).extraLabels.keys
    assertTrue(referenceKeys.containsAll(expectedKeys))
    AppLanguage.entries.filter { it !in coreLanguages }.forEach { language ->
      val strings = stringsForLanguage(language)
      assertEquals("${language.code} extra label keys", referenceKeys, strings.extraLabels.keys)
      strings.extraLabels.forEach { (key, value) -> assertTrue("${language.code} '$key' blank", value.isNotBlank()) }
      assertEquals(strings.extraLabels.getValue("Other (type manually)"), strings.engineTypeOtherLabel())
      assertEquals(strings.extraLabels.getValue("Netherlands"), strings.assemblyCountryLabel("netherlands"))
    }
    // Core languages keep their inline translations.
    assertEquals("Digər (əllə yaz)", stringsForLanguage(AppLanguage.AZERBAIJANI).engineTypeOtherLabel())
    assertEquals("Other (type manually)", StringsEn.engineTypeOtherLabel())
  }

  @Test
  fun obdHandlesEchoedCommandsAndCanHeadersCleanly() {
    val echoedRpm = "010C\rSEARCHING...\r41 0C 0F A0\r>"
    assertEquals(1000, ObdBluetoothManager.parseRpm(echoedRpm))

    val canPidCoolant = "7E8 03 41 05 82"
    assertEquals(130 - 40, ObdBluetoothManager.parseSingleBytePid(canPidCoolant, "4105")?.let { it - 40 })

    val echoedVolt = "ATRV\r14.1V"
    assertEquals(14.1, ObdBluetoothManager.parseBatteryVoltage(echoedVolt)!!, 0.01)
    assertNull(ObdBluetoothManager.parseBatteryVoltage("ELM327 v1.5"))
  }

  @Test
  fun obdParsesMultiFrameCanIsoTpAndCloneColonFrames() {
    val canMultiFrameDtc = "7E8 10 08 43 03 01 33 04 20\r7E8 21 03 00 00 00 00 00"
    assertEquals(listOf("P0133", "P0420", "P0300"), ObdBluetoothManager.parseDtcCodes(canMultiFrameDtc))

    val colonMultiFrame = "00A\n0: 43 02 01 71 03 01\n1: 00 00"
    assertEquals(listOf("P0171", "P0301"), ObdBluetoothManager.parseDtcCodes(colonMultiFrame))
  }

  @Test
  fun obdRejectsCloneErrorResponsesSafely() {
    listOf("NO DATA", "CAN ERROR", "UNABLE TO CONNECT", "LV RESET", "BUFFER FULL", "?").forEach { err ->
      assertNull("Expected null RPM for $err", ObdBluetoothManager.parseRpm(err))
      assertNull("Expected null volt for $err", ObdBluetoothManager.parseBatteryVoltage(err))
      assertTrue("Expected empty DTCs for $err", ObdBluetoothManager.parseDtcCodes(err).isEmpty())
    }
  }

  @Test
  fun carModeDisplaySpeedPrefersObdAndFallsBackToGps() {
    val gpsOnlyState = CarModeUiState(
      isLoading = false,
      obdTelemetry = null,
      liveTripState = LiveTripState(status = LiveTripStatus.RECORDING, currentSpeedKmh = 68.7),
    )
    assertEquals(68, gpsOnlyState.displaySpeedKmh)

    val obdOverrideState = gpsOnlyState.copy(
      obdTelemetry = ObdLiveTelemetry(speedKmh = 72),
    )
    assertEquals(72, obdOverrideState.displaySpeedKmh)

    val idleState = CarModeUiState(
      isLoading = false,
      obdTelemetry = null,
      liveTripState = LiveTripState(status = LiveTripStatus.IDLE, currentSpeedKmh = 45.0),
    )
    assertEquals(0, idleState.displaySpeedKmh)
  }
}
