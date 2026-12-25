package com.nibrascode.araba.core.model

import kotlinx.serialization.Serializable

@Serializable
enum class AppLanguage(
  val code: String,
  val nativeName: String,
  val isRtl: Boolean,
  val englishName: String = nativeName,
) {
  ENGLISH("en", "English", false, "English"),
  AZERBAIJANI("az", "Azərbaycan", false, "Azerbaijani"),
  TURKISH("tr", "Türkçe", false, "Turkish"),
  RUSSIAN("ru", "Русский", false, "Russian"),
  ARABIC("ar", "العربية", true, "Arabic"),
  GERMAN("de", "Deutsch", false, "German"),
  FRENCH("fr", "Français", false, "French"),
  SPANISH("es", "Español", false, "Spanish"),
  ITALIAN("it", "Italiano", false, "Italian"),
  PORTUGUESE("pt", "Português", false, "Portuguese"),
  CHINESE("zh", "中文 (简体)", false, "Chinese"),
  JAPANESE("ja", "日本語", false, "Japanese"),
  KOREAN("ko", "한국어", false, "Korean"),
  PERSIAN("fa", "فارسی", true, "Persian"),
  HINDI("hi", "हिन्दी", false, "Hindi"),
  UKRAINIAN("uk", "Українська", false, "Ukrainian"),
  POLISH("pl", "Polski", false, "Polish"),
  DUTCH("nl", "Nederlands", false, "Dutch"),
  SWEDISH("sv", "Svenska", false, "Swedish"),
  NORWEGIAN("no", "Norsk", false, "Norwegian"),
  DANISH("da", "Dansk", false, "Danish"),
  FINNISH("fi", "Suomi", false, "Finnish"),
  CZECH("cs", "Čeština", false, "Czech"),
  SLOVAK("sk", "Slovenčina", false, "Slovak"),
  ROMANIAN("ro", "Română", false, "Romanian"),
  HUNGARIAN("hu", "Magyar", false, "Hungarian"),
  GREEK("el", "Ελληνικά", false, "Greek"),
  BULGARIAN("bg", "Български", false, "Bulgarian"),
  CROATIAN("hr", "Hrvatski", false, "Croatian"),
  SERBIAN("sr", "Српски", false, "Serbian"),
  UZBEK("uz", "Oʻzbekcha", false, "Uzbek"),
  KAZAKH("kk", "Қазақша", false, "Kazakh"),
  GEORGIAN("ka", "ქართული", false, "Georgian"),
  KYRGYZ("ky", "Кыргызча", false, "Kyrgyz"),
  TURKMEN("tk", "Türkmençe", false, "Turkmen"),
  INDONESIAN("id", "Bahasa Indonesia", false, "Indonesian"),
  MALAY("ms", "Bahasa Melayu", false, "Malay"),
  VIETNAMESE("vi", "Tiếng Việt", false, "Vietnamese"),
  THAI("th", "ไทย", false, "Thai"),
  HEBREW("he", "עברית", true, "Hebrew"),
  URDU("ur", "اردو", true, "Urdu"),
  BENGALI("bn", "বাংলা", false, "Bengali"),
  SWAHILI("sw", "Kiswahili", false, "Swahili"),
  CHINESE_TRADITIONAL("zh-TW", "繁體中文", false, "Chinese (Traditional)"),
  BELARUSIAN("be", "Беларуская", false, "Belarusian"),
  TAJIK("tg", "Тоҷикӣ", false, "Tajik"),
  TATAR("tt", "Татарча", false, "Tatar"),
  ESTONIAN("et", "Eesti", false, "Estonian"),
  LATVIAN("lv", "Latviešu", false, "Latvian"),
  LITHUANIAN("lt", "Lietuvių", false, "Lithuanian"),
  SLOVENIAN("sl", "Slovenščina", false, "Slovenian"),
  BOSNIAN("bs", "Bosanski", false, "Bosnian"),
  ALBANIAN("sq", "Shqip", false, "Albanian"),
  MACEDONIAN("mk", "Македонски", false, "Macedonian"),
  MONGOLIAN("mn", "Монгол", false, "Mongolian"),
  CATALAN("ca", "Català", false, "Catalan"),
  GALICIAN("gl", "Galego", false, "Galician"),
  BASQUE("eu", "Euskara", false, "Basque"),
  IRISH("ga", "Gaeilge", false, "Irish"),
  ICELANDIC("is", "Íslenska", false, "Icelandic"),
  KURDISH("ku", "Kurdî", false, "Kurdish"),
  PASHTO("ps", "پښتو", true, "Pashto"),
  TAMIL("ta", "தமிழ்", false, "Tamil"),
  TELUGU("te", "తెలుగు", false, "Telugu"),
  MARATHI("mr", "मराठी", false, "Marathi"),
  GUJARATI("gu", "ગુજરાતી", false, "Gujarati"),
  PUNJABI("pa", "ਪੰਜਾਬੀ", false, "Punjabi"),
  NEPALI("ne", "नेपाली", false, "Nepali"),
  SINHALA("si", "සිංහල", false, "Sinhala"),
  FILIPINO("fil", "Filipino", false, "Filipino"),
  KHMER("km", "ខ្មែរ", false, "Khmer"),
  BURMESE("my", "မြန်မာ", false, "Burmese"),
  AMHARIC("am", "አማርኛ", false, "Amharic"),
  HAUSA("ha", "Hausa", false, "Hausa"),
  YORUBA("yo", "Yorùbá", false, "Yoruba"),
  AFRIKAANS("af", "Afrikaans", false, "Afrikaans");

  companion object {
    fun fromCode(code: String?): AppLanguage =
      entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
  }
}

@Serializable
enum class CountryRegion(
  val code: String,
  val defaultCurrency: CurrencyCode,
  val defaultDistanceUnit: DistanceUnit,
  val defaultLanguage: AppLanguage,
) {
  GLOBAL("GLOBAL", CurrencyCode.USD, DistanceUnit.KM, AppLanguage.ENGLISH),
  AZERBAIJAN("AZ", CurrencyCode.AZN, DistanceUnit.KM, AppLanguage.AZERBAIJANI),
  TURKEY("TR", CurrencyCode.TRY, DistanceUnit.KM, AppLanguage.TURKISH),
  SAUDI_ARABIA("SA", CurrencyCode.SAR, DistanceUnit.KM, AppLanguage.ARABIC),
  UAE("AE", CurrencyCode.AED, DistanceUnit.KM, AppLanguage.ARABIC),
  QATAR("QA", CurrencyCode.QAR, DistanceUnit.KM, AppLanguage.ARABIC),
  KUWAIT("KW", CurrencyCode.KWD, DistanceUnit.KM, AppLanguage.ARABIC),
  EUROPE("EU", CurrencyCode.EUR, DistanceUnit.KM, AppLanguage.ENGLISH),
  UNITED_KINGDOM("GB", CurrencyCode.GBP, DistanceUnit.MILES, AppLanguage.ENGLISH),
  UNITED_STATES("US", CurrencyCode.USD, DistanceUnit.MILES, AppLanguage.ENGLISH),
  RUSSIA("RU", CurrencyCode.RUB, DistanceUnit.KM, AppLanguage.RUSSIAN);

  companion object {
    fun fromCode(code: String?): CountryRegion =
      entries.firstOrNull { it.code == code } ?: GLOBAL
  }
}

@Serializable
enum class DistanceUnit(val key: String) {
  KM("km"),
  MILES("mi");

  companion object {
    fun fromKey(key: String?): DistanceUnit =
      entries.firstOrNull { it.key == key } ?: KM
  }
}

@Serializable
enum class ThemeMode(val key: String) {
  DARK("dark"),
  LIGHT("light"),
  SYSTEM("system");

  companion object {
    fun fromKey(key: String?): ThemeMode =
      entries.firstOrNull { it.key == key } ?: DARK
  }
}

@Serializable
enum class NumeralStyle(val key: String) {
  WESTERN("western"),
  ARABIC_INDIC("arabic_indic");

  companion object {
    fun fromKey(key: String?): NumeralStyle =
      entries.firstOrNull { it.key == key } ?: WESTERN
  }
}

@Serializable
enum class CurrencyCode(val code: String, val symbolEn: String, val symbolAr: String) {
  USD("USD", "$", "$"),
  EUR("EUR", "€", "€"),
  GBP("GBP", "£", "£"),
  AZN("AZN", "₼", "₼"),
  TRY("TRY", "₺", "₺"),
  SAR("SAR", "SAR", "ر.س"),
  AED("AED", "AED", "د.إ"),
  QAR("QAR", "QAR", "ر.ق"),
  KWD("KWD", "KWD", "د.ك"),
  BHD("BHD", "BHD", "د.ب"),
  OMR("OMR", "OMR", "ر.ع"),
  RUB("RUB", "₽", "₽"),
  CAD("CAD", "CA$", "CA$"),
  AUD("AUD", "A$", "A$"),
  JPY("JPY", "¥", "¥");

  companion object {
    fun fromCode(code: String?): CurrencyCode =
      entries.firstOrNull { it.code == code } ?: USD
  }
}

@Serializable
enum class FuelType(val key: String) {
  PETROL("petrol"),
  DIESEL("diesel"),
  HYBRID("hybrid"),
  PLUG_IN_HYBRID("plug_in_hybrid"),
  ELECTRIC("electric");

  companion object {
    fun fromKey(key: String?): FuelType =
      entries.firstOrNull { it.key == key } ?: PETROL
  }
}

@Serializable
enum class TransmissionType(val key: String) {
  AUTOMATIC("automatic"),
  MANUAL("manual"),
  CVT("cvt"),
  DCT("dct"),
  SINGLE_SPEED("single_speed");

  companion object {
    fun fromKey(key: String?): TransmissionType =
      entries.firstOrNull { it.key == key } ?: AUTOMATIC
  }
}

data class Vehicle(
  val id: Long = 0L,
  val manufacturer: String,
  val model: String,
  val modelYear: Int,
  val assemblyCountry: String = "",
  val trim: String = "",
  val vin: String = "",
  val registrationPlate: String,
  val engineType: String = "",
  val engineCapacityCc: Int? = null,
  val fuelType: FuelType = FuelType.PETROL,
  val transmission: TransmissionType = TransmissionType.AUTOMATIC,
  val currentOdometerKm: Int,
  val odometerUpdatedAt: Long = System.currentTimeMillis(),
  val purchaseDateMillis: Long? = null,
  val purchasePrice: Double? = null,
  val currency: CurrencyCode = CurrencyCode.USD,
  val imagePath: String? = null,
  val isArchived: Boolean = false,
  val isPrimary: Boolean = false,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
  val updatedAt: Long = System.currentTimeMillis(),
) {
  val displayTitle: String
    get() = listOf(manufacturer.trim(), model.trim()).filter { it.isNotEmpty() }.joinToString(" ")
}

data class UserPreferences(
  val privacyConsentAccepted: Boolean = false,
  val onboardingCompleted: Boolean = false,
  val language: AppLanguage = AppLanguage.ENGLISH,
  val countryRegion: CountryRegion = CountryRegion.GLOBAL,
  val distanceUnit: DistanceUnit = DistanceUnit.KM,
  val themeMode: ThemeMode = ThemeMode.DARK,
  val numeralStyle: NumeralStyle = NumeralStyle.WESTERN,
  val defaultCurrency: CurrencyCode = CurrencyCode.USD,
  val selectedVehicleId: Long? = null,
  val analyticsConsent: Boolean = false,
  val vaultLockEnabled: Boolean = false,
  val notificationsEnabled: Boolean = true,
  val btTriggerEnabled: Boolean = false,
  val btCarDeviceAddress: String = "",
  val btCarDeviceName: String = "",
  val dashboardQuickActionsCsv: String = "",
) {
  fun resolvedQuickActionKeys(): List<String> {
    val parsed = dashboardQuickActionsCsv.split(',').map { it.trim() }.filter { it.isNotEmpty() }
    return if (parsed.isNotEmpty()) parsed else DEFAULT_QUICK_ACTIONS
  }

  companion object {
    val DEFAULT_QUICK_ACTIONS = listOf(
      "fuel",
      "maintenance",
      "repairs",
      "fines",
      "workshops",
      "parking",
      "scanner",
      "inspection",
      "guide",
      "voice_lab",
      "car_mode",
    )
    val ALL_QUICK_ACTIONS = listOf(
      "fuel",
      "maintenance",
      "repairs",
      "tires",
      "fines",
      "workshops",
      "shared_garage",
      "inspection",
      "guide",
      "voice_lab",
      "car_mode",
      "parking",
      "ev",
      "trips",
      "documents",
      "reminders",
      "scanner",
      "sos",
      "ai",
      "obd",
      "health",
      "passport",
      "forecast",
    )
  }
}

// ==================== STAGE 2: MAINTENANCE ====================

@Serializable
enum class MaintenanceGroup(val key: String) {
  ENGINE("engine"),
  TRANSMISSION("transmission"),
  BRAKES("brakes"),
  TIRES("tires"),
  OTHER("other");

  companion object {
    fun fromKey(key: String?): MaintenanceGroup =
      entries.firstOrNull { it.key == key } ?: OTHER
  }
}

@Serializable
enum class MaintenanceItemType(
  val key: String,
  val group: MaintenanceGroup,
  val suggestedKmInterval: Int?,
  val suggestedDaysInterval: Int?,
) {
  ENGINE_OIL("engine_oil", MaintenanceGroup.ENGINE, 10_000, 180),
  OIL_FILTER("oil_filter", MaintenanceGroup.ENGINE, 10_000, 180),
  AIR_FILTER("air_filter", MaintenanceGroup.ENGINE, 20_000, 365),
  CABIN_FILTER("cabin_filter", MaintenanceGroup.ENGINE, 15_000, 365),
  SPARK_PLUGS("spark_plugs", MaintenanceGroup.ENGINE, 40_000, 730),
  COOLANT("coolant", MaintenanceGroup.ENGINE, 40_000, 730),
  BELTS("belts", MaintenanceGroup.ENGINE, 60_000, 1095),
  ENGINE_INSPECTION("engine_inspection", MaintenanceGroup.ENGINE, 20_000, 365),

  TRANSMISSION_OIL("transmission_oil", MaintenanceGroup.TRANSMISSION, 50_000, 1095),
  TRANSMISSION_FILTER("transmission_filter", MaintenanceGroup.TRANSMISSION, 50_000, 1095),
  GEARBOX_INSPECTION("gearbox_inspection", MaintenanceGroup.TRANSMISSION, 30_000, 730),

  BRAKE_PADS("brake_pads", MaintenanceGroup.BRAKES, 30_000, 730),
  BRAKE_DISCS("brake_discs", MaintenanceGroup.BRAKES, 60_000, 1460),
  BRAKE_FLUID("brake_fluid", MaintenanceGroup.BRAKES, 40_000, 730),
  BRAKE_INSPECTION("brake_inspection", MaintenanceGroup.BRAKES, 15_000, 365),

  TIRE_REPLACEMENT("tire_replacement", MaintenanceGroup.TIRES, 50_000, 1460),
  TIRE_ROTATION("tire_rotation", MaintenanceGroup.TIRES, 10_000, 180),
  TIRE_PRESSURE_CHECK("tire_pressure_check", MaintenanceGroup.TIRES, 2_000, 30),
  WHEEL_ALIGNMENT("wheel_alignment", MaintenanceGroup.TIRES, 20_000, 365),
  WHEEL_BALANCING("wheel_balancing", MaintenanceGroup.TIRES, 15_000, 365),
  TIRE_CONDITION("tire_condition", MaintenanceGroup.TIRES, 10_000, 180),

  BATTERY("battery", MaintenanceGroup.OTHER, 40_000, 730),
  AC_MAINTENANCE("ac_maintenance", MaintenanceGroup.OTHER, 20_000, 365),
  SUSPENSION("suspension", MaintenanceGroup.OTHER, 40_000, 730),
  STEERING("steering", MaintenanceGroup.OTHER, 40_000, 730),
  LIGHTS("lights", MaintenanceGroup.OTHER, null, 180),
  WIPERS("wipers", MaintenanceGroup.OTHER, null, 365),
  EXHAUST("exhaust", MaintenanceGroup.OTHER, 40_000, 730),
  CUSTOM("custom", MaintenanceGroup.OTHER, null, null);

  companion object {
    fun fromKey(key: String?): MaintenanceItemType =
      entries.firstOrNull { it.key == key } ?: CUSTOM
  }
}

enum class ScheduleStatus {
  UPCOMING,
  DUE_SOON,
  OVERDUE,
  UNKNOWN,
}

data class MaintenanceSchedule(
  val id: Long = 0L,
  val vehicleId: Long,
  val itemType: MaintenanceItemType,
  val customTitle: String = "",
  val intervalKm: Int? = null,
  val intervalDays: Int? = null,
  val lastServiceDateMillis: Long? = null,
  val lastServiceOdometerKm: Int? = null,
  val nextServiceDateMillis: Long? = null,
  val nextServiceMileageKm: Int? = null,
  val intervalSourceNote: String = "editable_general_guideline",
  val updatedAt: Long = System.currentTimeMillis(),
)

data class MaintenanceRecord(
  val id: Long = 0L,
  val vehicleId: Long,
  val itemType: MaintenanceItemType,
  val customTitle: String = "",
  val serviceDateMillis: Long,
  val odometerKm: Int,
  val nextServiceDateMillis: Long? = null,
  val nextServiceMileageKm: Int? = null,
  val cost: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val workshop: String = "",
  val partsUsed: String = "",
  val notes: String = "",
  val attachmentPath: String? = null,
  val createdAt: Long = System.currentTimeMillis(),
)

// ==================== STAGE 2: FUEL ====================

data class FuelLog(
  val id: Long = 0L,
  val vehicleId: Long,
  val dateMillis: Long,
  val odometerKm: Int,
  val liters: Double,
  val pricePerLiter: Double,
  val totalAmount: Double,
  val currency: CurrencyCode = CurrencyCode.USD,
  val station: String = "",
  val isFullTank: Boolean = true,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

data class FuelTrendPoint(
  val dateMillis: Long,
  val odometerKm: Int,
  val litersPer100Km: Double,
  val kmPerLiter: Double,
)

data class FuelAnalyticsSummary(
  val totalLiters: Double = 0.0,
  val totalCost: Double = 0.0,
  val monthlyCost: Double = 0.0,
  val yearlyCost: Double = 0.0,
  val averageLitersPer100Km: Double? = null,
  val latestLitersPer100Km: Double? = null,
  val consumptionSpikePercent: Double? = null,
  val averageKmPerLiter: Double? = null,
  val costPerKm: Double? = null,
  val estimatedRemainingRangeKm: Int? = null,
  val tankCapacityEstimatedLiters: Double? = null,
  val hasConsistentData: Boolean = false,
  val hasOdometerInconsistency: Boolean = false,
  val trendPoints: List<FuelTrendPoint> = emptyList(),
)

// ==================== STAGE 2: REPAIRS & TIRES ====================

data class RepairRecord(
  val id: Long = 0L,
  val vehicleId: Long,
  val dateMillis: Long,
  val odometerKm: Int,
  val systemCategory: MaintenanceGroup = MaintenanceGroup.ENGINE,
  val problemDescription: String,
  val symptoms: String = "",
  val suspectedCause: String = "",
  val confirmedDiagnosis: String = "",
  val repairPerformed: String = "",
  val replacedParts: String = "",
  val laborCost: Double = 0.0,
  val partsCost: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val workshop: String = "",
  val warrantyUntilMillis: Long? = null,
  val warrantyNotes: String = "",
  val attachmentPath: String? = null,
  val createdAt: Long = System.currentTimeMillis(),
) {
  val totalCost: Double get() = laborCost + partsCost
}

@Serializable
enum class TireActionType(val key: String) {
  REPLACEMENT("replacement"),
  ROTATION("rotation"),
  PRESSURE_CHECK("pressure_check"),
  ALIGNMENT("alignment"),
  BALANCING("balancing"),
  INSPECTION("inspection");

  companion object {
    fun fromKey(key: String?): TireActionType =
      entries.firstOrNull { it.key == key } ?: INSPECTION
  }
}

@Serializable
enum class TireConditionStatus(val key: String) {
  GOOD("good"),
  FAIR("fair"),
  WORN("worn"),
  REPLACE_SOON("replace_soon");

  companion object {
    fun fromKey(key: String?): TireConditionStatus =
      entries.firstOrNull { it.key == key } ?: GOOD
  }
}

data class TireRecord(
  val id: Long = 0L,
  val vehicleId: Long,
  val actionType: TireActionType,
  val positionLabel: String = "",
  val brand: String = "",
  val model: String = "",
  val size: String = "",
  val dotCode: String = "",
  val dateMillis: Long,
  val odometerKm: Int,
  val treadDepthMm: Double? = null,
  val pressurePsi: Double? = null,
  val conditionStatus: TireConditionStatus = TireConditionStatus.GOOD,
  val cost: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val workshop: String = "",
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

// ==================== STAGE 2: DOCUMENTS & VAULT ====================

@Serializable
enum class DocumentCategory(val key: String) {
  REGISTRATION("registration"),
  INSPECTION("inspection"),
  INSURANCE("insurance"),
  PURCHASE_CONTRACT("purchase_contract"),
  REPAIR_INVOICE("repair_invoice"),
  WARRANTY("warranty"),
  OTHER("other");

  companion object {
    fun fromKey(key: String?): DocumentCategory =
      entries.firstOrNull { it.key == key } ?: OTHER
  }
}

data class VehicleDocument(
  val id: Long = 0L,
  val vehicleId: Long,
  val category: DocumentCategory,
  val title: String,
  val documentNumber: String = "",
  val issuer: String = "",
  val issueDateMillis: Long? = null,
  val expiryDateMillis: Long? = null,
  val vaultFilePath: String? = null,
  val mimeType: String? = null,
  val originalFileName: String? = null,
  val isEncrypted: Boolean = false,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
  val updatedAt: Long = System.currentTimeMillis(),
)

// ==================== STAGE 3: EXPENSES, REMINDERS, HEALTH ====================

@Serializable
enum class ExpenseCategory(val key: String) {
  FUEL("fuel"),
  MAINTENANCE("maintenance"),
  REPAIRS("repairs"),
  INSURANCE("insurance"),
  INSPECTION("inspection"),
  PARKING("parking"),
  WASHING("washing"),
  ACCESSORIES("accessories"),
  OTHER("other");

  companion object {
    fun fromKey(key: String?): ExpenseCategory =
      entries.firstOrNull { it.key == key } ?: OTHER
  }
}

data class ExpenseRecord(
  val id: Long = 0L,
  val vehicleId: Long,
  val category: ExpenseCategory,
  val title: String,
  val amount: Double,
  val currency: CurrencyCode = CurrencyCode.USD,
  val dateMillis: Long,
  val odometerKm: Int? = null,
  val vendor: String = "",
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

data class UnifiedExpenseItem(
  val sourceId: Long,
  val sourceType: String, // "fuel", "maintenance", "repair", "tire", "expense"
  val vehicleId: Long,
  val vehicleName: String,
  val category: ExpenseCategory,
  val title: String,
  val amount: Double,
  val currency: CurrencyCode,
  val dateMillis: Long,
  val odometerKm: Int?,
)

@Serializable
enum class ReminderType(val key: String) {
  DOCUMENT_EXPIRY("document_expiry"),
  MAINTENANCE_DUE("maintenance_due"),
  CUSTOM("custom");

  companion object {
    fun fromKey(key: String?): ReminderType =
      entries.firstOrNull { it.key == key } ?: CUSTOM
  }
}

@Serializable
enum class ReminderStatus(val key: String) {
  ACTIVE("active"),
  SNOOZED("snoozed"),
  COMPLETED("completed");

  companion object {
    fun fromKey(key: String?): ReminderStatus =
      entries.firstOrNull { it.key == key } ?: ACTIVE
  }
}

data class ReminderItem(
  val id: Long = 0L,
  val vehicleId: Long,
  val type: ReminderType,
  val title: String,
  val description: String = "",
  val dueDateMillis: Long? = null,
  val dueOdometerKm: Int? = null,
  val repeatIntervalDays: Int? = null,
  val repeatIntervalKm: Int? = null,
  val status: ReminderStatus = ReminderStatus.ACTIVE,
  val snoozedUntilMillis: Long? = null,
  val linkedEntityType: String? = null,
  val linkedEntityId: Long? = null,
  val lastNotifiedMilestoneDays: Int? = null,
  val createdAt: Long = System.currentTimeMillis(),
  val updatedAt: Long = System.currentTimeMillis(),
)

enum class HealthArea {
  MAINTENANCE,
  OIL,
  TIRES,
  BRAKES,
  BATTERY,
  INSURANCE,
  INSPECTION,
  DOCUMENTS,
}

enum class HealthState {
  HEALTHY,
  ATTENTION_REQUIRED,
  OVERDUE,
  UNKNOWN,
}

data class HealthAreaAssessment(
  val area: HealthArea,
  val state: HealthState,
  val evidenceCount: Int,
  val detailKey: String,
  val daysRemaining: Int? = null,
  val kmRemaining: Int? = null,
)

data class VehicleHealthReport(
  val vehicleId: Long,
  val overallState: HealthState,
  val areas: List<HealthAreaAssessment>,
  val generatedAtMillis: Long = System.currentTimeMillis(),
  val overallScorePercent: Int = 50,
)

// ==================== STAGE 7: SOS, TRIPS, CHECKLIST, PASSPORT ====================

@Serializable
enum class TripType(val key: String) {
  PERSONAL("personal"),
  BUSINESS("business");

  companion object {
    fun fromKey(key: String?): TripType =
      entries.firstOrNull { it.key == key } ?: PERSONAL
  }
}

data class TripLog(
  val id: Long = 0L,
  val vehicleId: Long,
  val title: String,
  val tripType: TripType = TripType.PERSONAL,
  val startDateMillis: Long,
  val endDateMillis: Long? = null,
  val startOdometerKm: Int? = null,
  val endOdometerKm: Int? = null,
  val distanceKm: Int,
  val fuelUsedLiters: Double? = null,
  val extraCosts: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

data class ChecklistRun(
  val id: Long = 0L,
  val vehicleId: Long,
  val completedAtMillis: Long,
  val odometerKm: Int,
  val checkedKeys: Set<String>,
  val totalCount: Int,
  val notes: String = "",
)

@Serializable
enum class IncidentSeverity(val key: String) {
  MINOR("minor"),
  MODERATE("moderate"),
  SEVERE("severe");

  companion object {
    fun fromKey(key: String?): IncidentSeverity =
      entries.firstOrNull { it.key == key } ?: MINOR
  }
}

data class RoadsideIncident(
  val id: Long = 0L,
  val vehicleId: Long,
  val dateMillis: Long,
  val title: String,
  val locationNote: String = "",
  val otherPartyOrTow: String = "",
  val severity: IncidentSeverity = IncidentSeverity.MINOR,
  val notes: String = "",
  val photoPaths: List<String> = emptyList(),
  val createdAt: Long = System.currentTimeMillis(),
)

enum class WarningSeverity {
  CRITICAL_STOP,
  CAUTION_SERVICE,
  INFO_ADVISORY,
}

data class DashboardWarningLight(
  val id: String,
  val severity: WarningSeverity,
  val codeLabel: String,
)

data class ResalePassportOptions(
  val maskPlateAndVin: Boolean = false,
  val includeFinancialCosts: Boolean = false,
  val includeWorkshops: Boolean = true,
)

// ==================== STAGE 8: PARKING, EV CHARGING, SEASONAL & FORECAST ====================

data class ParkingSpot(
  val id: Long = 0L,
  val vehicleId: Long,
  val parkedAtMillis: Long,
  val latitude: Double? = null,
  val longitude: Double? = null,
  val zoneOrFloor: String = "",
  val meterExpiresAtMillis: Long? = null,
  val reminderSent: Boolean = false,
  val photoPath: String? = null,
  val notes: String = "",
)

@Serializable
enum class ChargerType(val key: String) {
  AC_HOME("ac_home"),
  AC_PUBLIC("ac_public"),
  DC_FAST("dc_fast");

  companion object {
    fun fromKey(key: String?): ChargerType =
      entries.firstOrNull { it.key == key } ?: AC_HOME
  }
}

data class EvChargingSession(
  val id: Long = 0L,
  val vehicleId: Long,
  val dateMillis: Long,
  val odometerKm: Int,
  val chargerType: ChargerType = ChargerType.AC_HOME,
  val energyKwh: Double,
  val pricePerKwh: Double,
  val totalCost: Double,
  val currency: CurrencyCode = CurrencyCode.USD,
  val startSocPercent: Int? = null,
  val endSocPercent: Int? = null,
  val stationName: String = "",
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

data class EvChargingAnalyticsSummary(
  val sessionCount: Int = 0,
  val totalEnergyKwh: Double = 0.0,
  val totalCost: Double = 0.0,
  val averageKwhPer100Km: Double? = null,
  val costPer100Km: Double? = null,
  val estimatedPetrolBaselineCostSavings: Double? = null,
)

@Serializable
enum class PrepSeason(val key: String) {
  SUMMER("summer"),
  WINTER("winter");

  companion object {
    fun fromKey(key: String?): PrepSeason =
      entries.firstOrNull { it.key == key } ?: SUMMER
  }
}

data class SeasonalPrepRecord(
  val id: Long = 0L,
  val vehicleId: Long,
  val season: PrepSeason,
  val seasonYear: Int,
  val checkedKeys: Set<String>,
  val updatedAtMillis: Long = System.currentTimeMillis(),
)

data class OwnershipForecastSummary(
  val estimatedMonthlyKm: Int = 0,
  val projectedFuelCost6M: Double = 0.0,
  val projectedFuelCost12M: Double = 0.0,
  val projectedMaintenanceCost6M: Double = 0.0,
  val projectedMaintenanceCost12M: Double = 0.0,
  val projectedTotal6M: Double = 0.0,
  val projectedTotal12M: Double = 0.0,
  val estimatedDueItemsNext6M: Int = 0,
  val dueItemTypesNext6M: List<MaintenanceItemType> = emptyList(),
  val hasReliableTelemetry: Boolean = false,
)

// ==================== STAGE 9: BUDGETS, LIVE TRIP, CLOUD SYNC, COMPARISON ====================

@Serializable
enum class BudgetPeriod(val key: String) {
  MONTHLY("monthly"),
  YEARLY("yearly");

  companion object {
    fun fromKey(key: String?): BudgetPeriod =
      entries.firstOrNull { it.key == key } ?: MONTHLY
  }
}

enum class BudgetAlertStatus {
  ON_TRACK,
  APPROACHING_80,
  EXCEEDED_100,
}

data class ExpenseBudget(
  val id: Long = 0L,
  val vehicleId: Long? = null,
  val category: ExpenseCategory? = null,
  val period: BudgetPeriod = BudgetPeriod.MONTHLY,
  val limitAmount: Double,
  val currency: CurrencyCode = CurrencyCode.USD,
  val alertAt80Percent: Boolean = true,
  val alertAt100Percent: Boolean = true,
  val lastNotifiedPeriodKey: String? = null,
  val lastNotifiedThreshold: Int? = null,
  val updatedAt: Long = System.currentTimeMillis(),
)

data class BudgetEvaluation(
  val budget: ExpenseBudget,
  val vehicleName: String? = null,
  val spentAmount: Double,
  val remainingAmount: Double,
  val progressRatio: Float,
  val percentUsed: Int,
  val status: BudgetAlertStatus,
  val periodKey: String,
)

enum class LiveTripStatus {
  IDLE,
  RECORDING,
  PAUSED,
}

data class LiveTripState(
  val status: LiveTripStatus = LiveTripStatus.IDLE,
  val vehicleId: Long? = null,
  val startedAtMillis: Long? = null,
  val accumulatedElapsedMillis: Long = 0L,
  val lastResumedAtMillis: Long? = null,
  val distanceMeters: Double = 0.0,
  val currentSpeedKmh: Double = 0.0,
  val avgSpeedKmh: Double = 0.0,
  val pointsCount: Int = 0,
  val gpsWaiting: Boolean = false,
  val hasLocationPermission: Boolean = false,
)

enum class RepairVsKeepAdvice {
  KEEP_HEALTHY,
  MONITOR_COSTS,
  CONSIDER_REPLACEMENT,
}

data class VehicleComparisonMetrics(
  val vehicle: Vehicle,
  val totalOwnershipCost: Double,
  val fuelAndEvCost: Double,
  val maintenanceAndTireCost: Double,
  val repairCost: Double,
  val repairCount: Int,
  val totalLoggedDistanceKm: Int,
  val costPer100Km: Double?,
  val avgLitersPer100Km: Double?,
  val avgKwhPer100Km: Double?,
  val healthScorePercent: Int,
  val estimatedMarketValue: Double?,
  val repairToValueRatioPercent: Double?,
  val advice: RepairVsKeepAdvice,
)

// ==================== STAGE 10: WORKSHOPS, WARRANTIES, FINES, BT TRIGGER ====================

@Serializable
enum class WorkshopSpecialty(val key: String) {
  GENERAL("general"),
  ENGINE("engine"),
  ELECTRICAL("electrical"),
  TIRES_BODY("tires_body"),
  DEALERSHIP("dealership");

  companion object {
    fun fromKey(key: String?): WorkshopSpecialty =
      entries.firstOrNull { it.key == key } ?: GENERAL
  }
}

data class WorkshopContact(
  val id: Long = 0L,
  val name: String,
  val specialty: WorkshopSpecialty = WorkshopSpecialty.GENERAL,
  val phone: String = "",
  val address: String = "",
  val rating: Int = 5,
  val isFavorite: Boolean = false,
  val notes: String = "",
  val updatedAt: Long = System.currentTimeMillis(),
)

enum class WarrantyStatus {
  ACTIVE,
  EXPIRING_SOON,
  EXPIRED,
}

data class PartWarranty(
  val id: Long = 0L,
  val vehicleId: Long,
  val partName: String,
  val brand: String = "",
  val workshopName: String = "",
  val installedAtMillis: Long,
  val installedOdometerKm: Int,
  val warrantyMonths: Int? = null,
  val warrantyKm: Int? = null,
  val expiresAtMillis: Long? = null,
  val expiresOdometerKm: Int? = null,
  val cost: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val notes: String = "",
  val lastNotifiedMilestoneDays: Int? = null,
  val createdAt: Long = System.currentTimeMillis(),
)

data class PartWarrantyEvaluation(
  val warranty: PartWarranty,
  val status: WarrantyStatus,
  val daysRemaining: Int?,
  val kmRemaining: Int?,
)

@Serializable
enum class ViolationRecordType(val key: String) {
  TRAFFIC_FINE("traffic_fine"),
  TOLL_FEE("toll_fee"),
  INSURANCE_CLAIM("insurance_claim");

  companion object {
    fun fromKey(key: String?): ViolationRecordType =
      entries.firstOrNull { it.key == key } ?: TRAFFIC_FINE
  }
}

@Serializable
enum class ViolationRecordStatus(val key: String) {
  UNPAID("unpaid"),
  PAID("paid"),
  DISPUTED("disputed"),
  IN_REVIEW("in_review"),
  SETTLED("settled");

  companion object {
    fun fromKey(key: String?): ViolationRecordStatus =
      entries.firstOrNull { it.key == key } ?: UNPAID
  }
}

data class TrafficFineAndClaim(
  val id: Long = 0L,
  val vehicleId: Long,
  val recordType: ViolationRecordType = ViolationRecordType.TRAFFIC_FINE,
  val title: String,
  val referenceNumber: String = "",
  val issueDateMillis: Long,
  val dueDateMillis: Long? = null,
  val amount: Double = 0.0,
  val currency: CurrencyCode = CurrencyCode.USD,
  val penaltyPoints: Int = 0,
  val status: ViolationRecordStatus = ViolationRecordStatus.UNPAID,
  val authorityOrInsurer: String = "",
  val notes: String = "",
  val lastNotifiedMilestoneDays: Int? = null,
  val createdAt: Long = System.currentTimeMillis(),
  val updatedAt: Long = System.currentTimeMillis(),
)

data class BluetoothPairedDevice(
  val name: String,
  val address: String,
)

// ==================== STAGE 11: SEARCH, INSPECTION, SPEC CARD, PACE & VOICE ====================

enum class SearchResultCategory(val key: String) {
  ALL("all"),
  MAINTENANCE("maintenance"),
  FUEL("fuel"),
  REPAIR("repair"),
  TIRE("tire"),
  EXPENSE("expense"),
  FINES("fines"),
  WARRANTY("warranty"),
  WORKSHOP("workshop"),
  DOCUMENT("document"),
  TRIP("trip"),
  EV("ev"),
  INSPECTION("inspection"),
}

data class GlobalSearchResultItem(
  val uniqueId: String,
  val category: SearchResultCategory,
  val title: String,
  val subtitle: String,
  val vehicleName: String = "",
  val dateMillis: Long? = null,
  val amountLabel: String? = null,
  val routeKey: String,
)

@Serializable
enum class InspectionStatus(val key: String) {
  PASS("pass"),
  ATTENTION("attention"),
  FAIL("fail");

  companion object {
    fun fromKey(key: String?): InspectionStatus =
      entries.firstOrNull { it.key == key } ?: PASS
  }
}

@Serializable
enum class InspectionChecklistCategory(val key: String) {
  EXTERIOR("exterior"),
  ENGINE_FLUIDS("engine_fluids"),
  DRIVETRAIN_SUSPENSION("drivetrain_suspension"),
  TIRES_BRAKES("tires_brakes"),
  INTERIOR_ELECTRICAL("interior_electrical"),
  DOCUMENTS("documents"),
}

data class InspectionChecklistItemDef(
  val key: String,
  val category: InspectionChecklistCategory,
)

data class InspectionReport(
  val id: Long = 0L,
  val vehicleId: Long,
  val title: String,
  val inspectorOrSeller: String = "",
  val inspectedAtMillis: Long = System.currentTimeMillis(),
  val odometerKm: Int = 0,
  val itemStatuses: Map<String, InspectionStatus> = emptyMap(),
  val scorePercent: Int = 100,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

data class VehicleTechnicalSpecs(
  val vehicleId: Long,
  val oilViscosity: String = "",
  val oilCapacityLiters: String = "",
  val coolantSpec: String = "",
  val brakeFluidSpec: String = "",
  val tirePressureFrontPsi: String = "",
  val tirePressureRearPsi: String = "",
  val wheelBoltPattern: String = "",
  val wiperSizes: String = "",
  val headlightBulb: String = "",
  val batterySpec: String = "",
  val sparkPlugCode: String = "",
  val filterCodes: String = "",
  val notes: String = "",
  val updatedAt: Long = System.currentTimeMillis(),
) {
  val hasAnySpec: Boolean
    get() = listOf(
      oilViscosity,
      oilCapacityLiters,
      coolantSpec,
      brakeFluidSpec,
      tirePressureFrontPsi,
      tirePressureRearPsi,
      wheelBoltPattern,
      wiperSizes,
      headlightBulb,
      batterySpec,
      sparkPlugCode,
      filterCodes,
      notes,
    ).any { it.isNotBlank() }
}

data class DrivingPacePrediction(
  val averageDailyKm: Double = 0.0,
  val weeklyKm: Int = 0,
  val monthlyKm: Int = 0,
  val sampleSpanDays: Int = 0,
  val soonestItemType: MaintenanceItemType? = null,
  val soonestCustomTitle: String = "",
  val soonestRemainingKm: Int? = null,
  val estimatedDaysUntilDue: Int? = null,
)

enum class VoiceQuickLogType {
  FUEL,
  EXPENSE,
  ODOMETER,
  PARKING,
  MAINTENANCE,
  REPAIR,
  UNKNOWN,
}

data class ParsedVoiceCommand(
  val rawText: String,
  val actionType: VoiceQuickLogType,
  val amount: Double? = null,
  val liters: Double? = null,
  val odometerKm: Int? = null,
  val titleOrNote: String = "",
  val repairCategory: MaintenanceGroup? = null,
)

// ==================== STAGE 12: ASSEMBLY COUNTRY & LOCALIZED MODEL ADVISORY ====================

enum class AdvisoryRiskLevel {
  LOW,
  MODERATE,
  HIGH,
}

data class VehicleModelAdvisory(
  val riskLevel: AdvisoryRiskLevel,
  val overviewNote: String,
  val assemblyCountryNote: String,
  val mileageStageNote: String,
  val commonIssues: List<String>,
  val attentionPoints: List<String>,
  val oilSchedule: com.nibrascode.araba.data.calculator.VehicleOilScheduleSummary? = null,
)

