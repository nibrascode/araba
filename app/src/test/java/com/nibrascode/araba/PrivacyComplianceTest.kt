package com.nibrascode.araba

import com.nibrascode.araba.core.designsystem.PermissionPurpose
import com.nibrascode.araba.core.designsystem.body
import com.nibrascode.araba.core.designsystem.title
import com.nibrascode.araba.core.i18n.PrivacyStrings
import com.nibrascode.araba.core.i18n.PrivacyStringsEn
import com.nibrascode.araba.core.i18n.stringsForLanguage
import com.nibrascode.araba.core.i18n.StringsAr
import com.nibrascode.araba.core.i18n.StringsAz
import com.nibrascode.araba.core.i18n.StringsEn
import com.nibrascode.araba.core.i18n.StringsRu
import com.nibrascode.araba.core.i18n.StringsTr
import com.nibrascode.araba.core.model.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PrivacyComplianceTest {

  private val core = listOf(StringsEn, StringsAz, StringsTr, StringsRu, StringsAr)

  private fun PrivacyStrings.allValues(): List<String> =
    PrivacyStrings::class.java.methods
      .filter { it.name.startsWith("get") && it.parameterCount == 0 && it.returnType == String::class.java }
      .map { it.invoke(this) as String }

  @Test
  fun everyCoreLanguageHasCompletePrivacyStrings() {
    core.forEach { lang ->
      val values = lang.privacy.allValues()
      assertTrue(values.size >= 30)
      values.forEach { assertTrue("blank privacy string in ${lang.appName}", it.isNotBlank()) }
      PermissionPurpose.entries.forEach {
        assertTrue(it.title(lang.privacy).isNotBlank())
        assertTrue(it.body(lang.privacy).isNotBlank())
      }
    }
  }

  @Test
  fun coreLanguagesAreTranslatedNotEnglishFallback() {
    listOf(StringsAz, StringsTr, StringsRu, StringsAr).forEach { lang ->
      assertNotEquals(PrivacyStringsEn.permLocationBody, lang.privacy.permLocationBody)
      assertNotEquals(StringsEn.aboutPrivacyBody, lang.aboutPrivacyBody)
    }
  }

  @Test
  fun privacyTextNoLongerClaimsEverythingStaysOnDevice() {
    core.forEach { lang ->
      assertFalse(lang.aboutPrivacyBody.contains("exclusively", ignoreCase = true))
      assertTrue("privacy text must mention Firebase", lang.aboutPrivacyBody.contains("Firebase"))
      assertTrue("privacy text must mention Gemini", lang.aboutPrivacyBody.contains("Gemini"))
    }
  }

  @Test
  fun everyLanguageHasTranslatedPrivacyStrings() {
    AppLanguage.entries.filter { it != AppLanguage.ENGLISH }.forEach { language ->
      val lang = stringsForLanguage(language)
      lang.privacy.allValues().forEach { assertTrue("blank privacy string in ${language.code}", it.isNotBlank()) }
      assertNotEquals("${language.code} privacy falls back to English", PrivacyStringsEn.permLocationBody, lang.privacy.permLocationBody)
      assertNotEquals("${language.code} privacy falls back to English", PrivacyStringsEn.deleteAccountBtn, lang.privacy.deleteAccountBtn)
      assertNotEquals("${language.code} about text falls back to English", StringsEn.aboutPrivacyBody, lang.aboutPrivacyBody)
      assertTrue("${language.code} privacy text must mention Firebase", lang.aboutPrivacyBody.contains("Firebase"))
      assertTrue("${language.code} privacy text must mention Gemini", lang.aboutPrivacyBody.contains("Gemini"))
    }
  }
}
