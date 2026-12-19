package com.nibrascode.araba

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AppIdentityRobolectricTest {

  @Test
  fun `app is branded MyCar Garage under the Nibras Code package`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    assertEquals("MyCar Garage", context.getString(R.string.app_name))
    assertEquals("com.nibrascode.araba", BuildConfig.APPLICATION_ID)
    assertTrue(BuildConfig.VERSION_CODE >= 1_000_000)
  }

  @Test
  fun `ai model ids are configured`() {
    assertTrue(BuildConfig.AI_PRIMARY_MODEL.startsWith("gemini-"))
    assertTrue(BuildConfig.AI_FALLBACK_MODEL.startsWith("gemini-"))
  }
}
