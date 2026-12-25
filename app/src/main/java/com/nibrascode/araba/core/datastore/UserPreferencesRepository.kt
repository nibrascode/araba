package com.nibrascode.araba.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.CountryRegion
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.NumeralStyle
import com.nibrascode.araba.core.model.ThemeMode
import com.nibrascode.araba.core.model.UserPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

private val Context.carCareDataStore: DataStore<Preferences> by preferencesDataStore(name = "carcare_prefs")

@Singleton
class UserPreferencesRepository @Inject constructor(
  @ApplicationContext private val context: Context,
) {
  private object Keys {
    val PRIVACY_CONSENT_ACCEPTED = booleanPreferencesKey("privacy_consent_accepted")
    val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    val LANGUAGE = stringPreferencesKey("language")
    val COUNTRY_REGION = stringPreferencesKey("country_region")
    val DISTANCE_UNIT = stringPreferencesKey("distance_unit")
    val THEME_MODE = stringPreferencesKey("theme_mode")
    val NUMERAL_STYLE = stringPreferencesKey("numeral_style")
    val DEFAULT_CURRENCY = stringPreferencesKey("default_currency")
    val SELECTED_VEHICLE_ID = longPreferencesKey("selected_vehicle_id")
    val ANALYTICS_CONSENT = booleanPreferencesKey("analytics_consent")
    val VAULT_LOCK_ENABLED = booleanPreferencesKey("vault_lock_enabled")
    val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
    val BT_TRIGGER_ENABLED = booleanPreferencesKey("bt_trigger_enabled")
    val BT_CAR_ADDRESS = stringPreferencesKey("bt_car_address")
    val BT_CAR_NAME = stringPreferencesKey("bt_car_name")
    val DASHBOARD_QUICK_ACTIONS = stringPreferencesKey("dashboard_quick_actions")
    val EXPLICIT_LANGUAGE_SET = booleanPreferencesKey("explicit_language_set")
  }

  val preferences: Flow<UserPreferences> = context.carCareDataStore.data.map { prefs ->
    val localeDefaults = detectLocaleDefaults()
    val detectedCountry = CountryRegion.fromCode(prefs[Keys.COUNTRY_REGION] ?: localeDefaults.countryRegion.code)
    val detectedLanguage = AppLanguage.fromCode(
      prefs[Keys.LANGUAGE] ?: detectedCountry.defaultLanguage.code,
    )
    val detectedDistance = DistanceUnit.fromKey(
      prefs[Keys.DISTANCE_UNIT] ?: detectedCountry.defaultDistanceUnit.key,
    )
    val detectedCurrency = CurrencyCode.fromCode(
      prefs[Keys.DEFAULT_CURRENCY] ?: detectedCountry.defaultCurrency.code,
    )
    val detectedNumerals = NumeralStyle.fromKey(
      prefs[Keys.NUMERAL_STYLE] ?: localeDefaults.numeralStyle.key,
    )
    UserPreferences(
      privacyConsentAccepted = prefs[Keys.PRIVACY_CONSENT_ACCEPTED] ?: false,
      onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
      language = detectedLanguage,
      countryRegion = detectedCountry,
      distanceUnit = detectedDistance,
      themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
      numeralStyle = detectedNumerals,
      defaultCurrency = detectedCurrency,
      selectedVehicleId = prefs[Keys.SELECTED_VEHICLE_ID],
      analyticsConsent = prefs[Keys.ANALYTICS_CONSENT] ?: false,
      vaultLockEnabled = prefs[Keys.VAULT_LOCK_ENABLED] ?: false,
      notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
      btTriggerEnabled = prefs[Keys.BT_TRIGGER_ENABLED] ?: false,
      btCarDeviceAddress = prefs[Keys.BT_CAR_ADDRESS] ?: "",
      btCarDeviceName = prefs[Keys.BT_CAR_NAME] ?: "",
      dashboardQuickActionsCsv = prefs[Keys.DASHBOARD_QUICK_ACTIONS] ?: "",
    )
  }

  suspend fun setPrivacyConsentAccepted(accepted: Boolean) {
    context.carCareDataStore.edit { it[Keys.PRIVACY_CONSENT_ACCEPTED] = accepted }
  }

  suspend fun setOnboardingCompleted(completed: Boolean) {
    context.carCareDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
  }

  suspend fun setLanguage(language: AppLanguage) {
    context.carCareDataStore.edit { prefs ->
      prefs[Keys.LANGUAGE] = language.code
      prefs[Keys.EXPLICIT_LANGUAGE_SET] = true
    }
  }

  suspend fun setCountryRegion(country: CountryRegion, syncDefaults: Boolean = true) {
    context.carCareDataStore.edit { prefs ->
      prefs[Keys.COUNTRY_REGION] = country.code
      if (syncDefaults) {
        if (prefs[Keys.EXPLICIT_LANGUAGE_SET] != true) {
          prefs[Keys.LANGUAGE] = country.defaultLanguage.code
        }
        prefs[Keys.DEFAULT_CURRENCY] = country.defaultCurrency.code
        prefs[Keys.DISTANCE_UNIT] = country.defaultDistanceUnit.key
      }
    }
  }

  suspend fun setDistanceUnit(unit: DistanceUnit) {
    context.carCareDataStore.edit { it[Keys.DISTANCE_UNIT] = unit.key }
  }

  suspend fun setThemeMode(mode: ThemeMode) {
    context.carCareDataStore.edit { it[Keys.THEME_MODE] = mode.key }
  }

  suspend fun setNumeralStyle(style: NumeralStyle) {
    context.carCareDataStore.edit { it[Keys.NUMERAL_STYLE] = style.key }
  }

  suspend fun setDefaultCurrency(currency: CurrencyCode) {
    context.carCareDataStore.edit { it[Keys.DEFAULT_CURRENCY] = currency.code }
  }

  suspend fun setSelectedVehicleId(vehicleId: Long?) {
    context.carCareDataStore.edit { prefs ->
      if (vehicleId == null) {
        prefs.remove(Keys.SELECTED_VEHICLE_ID)
      } else {
        prefs[Keys.SELECTED_VEHICLE_ID] = vehicleId
      }
    }
  }

  suspend fun setAnalyticsConsent(consent: Boolean) {
    context.carCareDataStore.edit { it[Keys.ANALYTICS_CONSENT] = consent }
  }

  suspend fun setVaultLockEnabled(enabled: Boolean) {
    context.carCareDataStore.edit { it[Keys.VAULT_LOCK_ENABLED] = enabled }
  }

  suspend fun setNotificationsEnabled(enabled: Boolean) {
    context.carCareDataStore.edit { it[Keys.NOTIFICATIONS_ENABLED] = enabled }
  }

  suspend fun setBluetoothTriggerEnabled(enabled: Boolean) {
    context.carCareDataStore.edit { it[Keys.BT_TRIGGER_ENABLED] = enabled }
  }

  suspend fun setBluetoothCarDevice(name: String, address: String) {
    context.carCareDataStore.edit { prefs ->
      prefs[Keys.BT_CAR_NAME] = name.trim()
      prefs[Keys.BT_CAR_ADDRESS] = address.trim()
    }
  }

  suspend fun setDashboardQuickActions(keys: List<String>) {
    context.carCareDataStore.edit { prefs ->
      prefs[Keys.DASHBOARD_QUICK_ACTIONS] = keys.distinct().joinToString(",")
    }
  }

  companion object {
    fun detectLocaleDefaults(locale: Locale = Locale.getDefault()): UserPreferences {
      val langCode = locale.language.lowercase(Locale.US)
      val countryCode = locale.country.uppercase(Locale.US)
      val appLanguage = AppLanguage.fromCode(langCode)
      val region = when (countryCode) {
        "AZ" -> CountryRegion.AZERBAIJAN
        "TR" -> CountryRegion.TURKEY
        "SA" -> CountryRegion.SAUDI_ARABIA
        "AE" -> CountryRegion.UAE
        "QA" -> CountryRegion.QATAR
        "KW" -> CountryRegion.KUWAIT
        "GB", "UK" -> CountryRegion.UNITED_KINGDOM
        "US" -> CountryRegion.UNITED_STATES
        "RU" -> CountryRegion.RUSSIA
        "DE", "FR", "IT", "ES", "NL", "PL", "BE", "AT", "SE", "FI", "GR", "PT" -> CountryRegion.EUROPE
        else -> when (appLanguage) {
          AppLanguage.AZERBAIJANI -> CountryRegion.AZERBAIJAN
          AppLanguage.TURKISH -> CountryRegion.TURKEY
          AppLanguage.RUSSIAN -> CountryRegion.RUSSIA
          AppLanguage.ARABIC -> CountryRegion.SAUDI_ARABIA
          else -> CountryRegion.GLOBAL
        }
      }
      val numerals = if (appLanguage == AppLanguage.ARABIC) {
        NumeralStyle.WESTERN // Western default; user can switch to Arabic-Indic anytime
      } else {
        NumeralStyle.WESTERN
      }
      return UserPreferences(
        language = appLanguage,
        countryRegion = region,
        distanceUnit = region.defaultDistanceUnit,
        defaultCurrency = region.defaultCurrency,
        numeralStyle = numerals,
      )
    }
  }
}
