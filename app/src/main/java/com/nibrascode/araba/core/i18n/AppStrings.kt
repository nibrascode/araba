package com.nibrascode.araba.core.i18n

import androidx.compose.runtime.staticCompositionLocalOf
import com.nibrascode.araba.core.i18n.languages.StringsAf
import com.nibrascode.araba.core.i18n.languages.StringsAm
import com.nibrascode.araba.core.i18n.languages.StringsBe
import com.nibrascode.araba.core.i18n.languages.StringsBg
import com.nibrascode.araba.core.i18n.languages.StringsBn
import com.nibrascode.araba.core.i18n.languages.StringsBs
import com.nibrascode.araba.core.i18n.languages.StringsCa
import com.nibrascode.araba.core.i18n.languages.StringsCs
import com.nibrascode.araba.core.i18n.languages.StringsDa
import com.nibrascode.araba.core.i18n.languages.StringsDe
import com.nibrascode.araba.core.i18n.languages.StringsEl
import com.nibrascode.araba.core.i18n.languages.StringsEs
import com.nibrascode.araba.core.i18n.languages.StringsEt
import com.nibrascode.araba.core.i18n.languages.StringsEu
import com.nibrascode.araba.core.i18n.languages.StringsFa
import com.nibrascode.araba.core.i18n.languages.StringsFi
import com.nibrascode.araba.core.i18n.languages.StringsFil
import com.nibrascode.araba.core.i18n.languages.StringsFr
import com.nibrascode.araba.core.i18n.languages.StringsGa
import com.nibrascode.araba.core.i18n.languages.StringsGl
import com.nibrascode.araba.core.i18n.languages.StringsGu
import com.nibrascode.araba.core.i18n.languages.StringsHa
import com.nibrascode.araba.core.i18n.languages.StringsHe
import com.nibrascode.araba.core.i18n.languages.StringsHi
import com.nibrascode.araba.core.i18n.languages.StringsHr
import com.nibrascode.araba.core.i18n.languages.StringsHu
import com.nibrascode.araba.core.i18n.languages.StringsId
import com.nibrascode.araba.core.i18n.languages.StringsIs
import com.nibrascode.araba.core.i18n.languages.StringsIt
import com.nibrascode.araba.core.i18n.languages.StringsJa
import com.nibrascode.araba.core.i18n.languages.StringsKa
import com.nibrascode.araba.core.i18n.languages.StringsKk
import com.nibrascode.araba.core.i18n.languages.StringsKm
import com.nibrascode.araba.core.i18n.languages.StringsKo
import com.nibrascode.araba.core.i18n.languages.StringsKu
import com.nibrascode.araba.core.i18n.languages.StringsKy
import com.nibrascode.araba.core.i18n.languages.StringsLt
import com.nibrascode.araba.core.i18n.languages.StringsLv
import com.nibrascode.araba.core.i18n.languages.StringsMk
import com.nibrascode.araba.core.i18n.languages.StringsMn
import com.nibrascode.araba.core.i18n.languages.StringsMr
import com.nibrascode.araba.core.i18n.languages.StringsMs
import com.nibrascode.araba.core.i18n.languages.StringsMy
import com.nibrascode.araba.core.i18n.languages.StringsNe
import com.nibrascode.araba.core.i18n.languages.StringsNl
import com.nibrascode.araba.core.i18n.languages.StringsNo
import com.nibrascode.araba.core.i18n.languages.StringsPa
import com.nibrascode.araba.core.i18n.languages.StringsPl
import com.nibrascode.araba.core.i18n.languages.StringsPs
import com.nibrascode.araba.core.i18n.languages.StringsPt
import com.nibrascode.araba.core.i18n.languages.StringsRo
import com.nibrascode.araba.core.i18n.languages.StringsSi
import com.nibrascode.araba.core.i18n.languages.StringsSk
import com.nibrascode.araba.core.i18n.languages.StringsSl
import com.nibrascode.araba.core.i18n.languages.StringsSq
import com.nibrascode.araba.core.i18n.languages.StringsSr
import com.nibrascode.araba.core.i18n.languages.StringsSv
import com.nibrascode.araba.core.i18n.languages.StringsSw
import com.nibrascode.araba.core.i18n.languages.StringsTa
import com.nibrascode.araba.core.i18n.languages.StringsTe
import com.nibrascode.araba.core.i18n.languages.StringsTg
import com.nibrascode.araba.core.i18n.languages.StringsTh
import com.nibrascode.araba.core.i18n.languages.StringsTk
import com.nibrascode.araba.core.i18n.languages.StringsTt
import com.nibrascode.araba.core.i18n.languages.StringsUk
import com.nibrascode.araba.core.i18n.languages.StringsUr
import com.nibrascode.araba.core.i18n.languages.StringsUz
import com.nibrascode.araba.core.i18n.languages.StringsVi
import com.nibrascode.araba.core.i18n.languages.StringsYo
import com.nibrascode.araba.core.i18n.languages.StringsZh
import com.nibrascode.araba.core.i18n.languages.StringsZhTw
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.BudgetAlertStatus
import com.nibrascode.araba.core.model.BudgetPeriod
import com.nibrascode.araba.core.model.ChargerType
import com.nibrascode.araba.core.model.CountryRegion
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.DocumentCategory
import com.nibrascode.araba.core.model.ExpenseCategory
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.HealthArea
import com.nibrascode.araba.core.model.HealthState
import com.nibrascode.araba.core.model.IncidentSeverity
import com.nibrascode.araba.core.model.InspectionChecklistCategory
import com.nibrascode.araba.core.model.InspectionStatus
import com.nibrascode.araba.core.model.MaintenanceGroup
import com.nibrascode.araba.core.model.MaintenanceItemType
import com.nibrascode.araba.core.model.PrepSeason
import com.nibrascode.araba.core.model.RepairVsKeepAdvice
import com.nibrascode.araba.core.model.ScheduleStatus
import com.nibrascode.araba.core.model.SearchResultCategory
import com.nibrascode.araba.core.model.ThemeMode
import com.nibrascode.araba.core.model.TireActionType
import com.nibrascode.araba.core.model.TireConditionStatus
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.TripType
import com.nibrascode.araba.core.model.ViolationRecordStatus
import com.nibrascode.araba.core.model.ViolationRecordType
import com.nibrascode.araba.core.model.WarningSeverity
import com.nibrascode.araba.core.model.WarrantyStatus
import com.nibrascode.araba.core.model.WorkshopSpecialty

interface AppStrings {
  val appName: String
  /** Privacy, data deletion and permission disclosure strings. */
  val privacy: PrivacyStrings get() = PrivacyStringsEn
  /**
   * Translations for labels that are not backed by their own property (engine type presets,
   * extra assembly countries, engine picker hints), keyed by the English text. The five core
   * languages keep their inline translations below; every other language fills this map.
   */
  val extraLabels: Map<String, String> get() = emptyMap()
  val unitKm: String
  val unitMi: String
  val unitCc: String
  // Navigation
  val navDashboard: String
  val navGarage: String
  val navServices: String
  val navAnalytics: String
  val navTools: String
  val navSettings: String
  // Onboarding
  val onboardingTitle: String
  val onboardingSubtitle: String
  val onboardingHighlightOfflineTitle: String
  val onboardingHighlightOfflineDesc: String
  val onboardingHighlightGlobalTitle: String
  val onboardingHighlightGlobalDesc: String
  val onboardingHighlightPrivacyTitle: String
  val onboardingHighlightPrivacyDesc: String
  val onboardingSelectLanguage: String
  val onboardingSelectCountry: String
  val onboardingSelectDistanceUnit: String
  val onboardingSelectNumerals: String
  val onboardingSelectCurrency: String
  val onboardingGetStarted: String
  val onboardingHeroContentDesc: String
  // Countries
  val countryGlobal: String
  val countryAzerbaijan: String
  val countryTurkey: String
  val countrySaudiArabia: String
  val countryUae: String
  val countryQatar: String
  val countryKuwait: String
  val countryEurope: String
  val countryUk: String
  val countryUs: String
  val countryRussia: String
  // Distance units
  val distanceKmLabel: String
  val distanceMilesLabel: String
  // Dashboard
  val dashboardTitle: String
  val dashboardGreeting: String
  val dashboardActiveVehicle: String
  val dashboardSwitchVehicle: String
  val dashboardCurrentOdometer: String
  val dashboardUpdateOdometer: String
  val dashboardOdometerUpdatedOn: String
  val dashboardEmptyTitle: String
  val dashboardEmptyDesc: String
  val dashboardAddFirstVehicle: String
  val dashboardGarageSummary: String
  val dashboardActiveCountLabel: String
  val dashboardArchivedCountLabel: String
  val dashboardPrimaryBadge: String
  val dashboardQuickActions: String
  val dashboardViewProfile: String
  val dashboardOpenGarage: String
  val dashboardAddVehicle: String
  val dashboardSystemStatusTitle: String
  val dashboardHealthSummaryLabel: String
  val dashboardHealthUnknownLabel: String
  val dashboardHealthUnknownExplain: String
  val dashboardDocumentsLabel: String
  val docDescGlobal: String
  val docDescAzerbaijan: String
  val docDescTurkey: String
  val docDescSaudi: String
  val docDescUae: String
  val docDescQatarKuwait: String
  val docDescEurope: String
  val docDescUk: String
  val docDescUs: String
  val docDescRussia: String
  // Garage
  val garageTitle: String
  val garageTabActive: String
  val garageTabArchived: String
  val garageSearchHint: String
  val garageEmptyActiveTitle: String
  val garageEmptyActiveDesc: String
  val garageEmptyArchivedTitle: String
  val garageEmptyArchivedDesc: String
  val garageNoSearchMatch: String
  val garageSetPrimary: String
  val garageArchiveAction: String
  val garageRestoreAction: String
  val garageDeleteAction: String
  val garageEditAction: String
  val garageConfirmArchiveTitle: String
  val garageConfirmArchiveMessage: String
  val garageConfirmDeleteTitle: String
  val garageConfirmDeleteMessage: String
  val confirm: String
  val cancel: String
  val save: String
  val back: String
  // Registration
  val regAddTitle: String
  val regEditTitle: String
  val regSectionIdentity: String
  val regSectionPowertrain: String
  val regSectionOwnership: String
  val regVehiclePhoto: String
  val regPickPhoto: String
  val regRemovePhoto: String
  val regManufacturer: String
  val regModel: String
  val regModelYear: String
  val regTrim: String
  val regVin: String
  val regPlate: String
  val regEngineType: String
  val regEngineCapacity: String
  val regFuelType: String
  val regTransmission: String
  val regOdometerKm: String
  val regOdometerMi: String
  val regPurchaseDate: String
  val regSelectDate: String
  val regClearDate: String
  val regPurchasePrice: String
  val regCurrency: String
  val regNotes: String
  val regPrimaryToggle: String
  val regSaveVehicle: String
  val regUpdateVehicle: String
  // Validation
  val errManufacturerRequired: String
  val errModelRequired: String
  val errYearInvalid: String
  val errPlateRequired: String
  val errOdometerInvalid: String
  val errVinInvalid: String
  val errEngineCapacityInvalid: String
  val errPriceInvalid: String
  val msgVehicleSaved: String
  val msgVehicleDeleted: String
  val msgOdometerUpdated: String
  val msgInvalidOdometerInput: String
  // Profile
  val profileTitle: String
  val profileNotFound: String
  val profileTechnicalSpecs: String
  val profileOwnershipRecord: String
  val profileNotSpecified: String
  val profileStatusActive: String
  val profileStatusArchived: String
  val profileOdometerDialogTitle: String
  val profileNewOdometerKmLabel: String
  val profileNewOdometerMiLabel: String
  val profileOdometerWarningLower: String
  // Fuel & Trans
  val fuelPetrol: String
  val fuelDiesel: String
  val fuelHybrid: String
  val fuelPlugInHybrid: String
  val fuelElectric: String
  val transAutomatic: String
  val transManual: String
  val transCvt: String
  val transDct: String
  val transSingleSpeed: String
  // Settings & About
  val settingsTitle: String
  val settingsAppearanceSection: String
  val settingsThemeLabel: String
  val themeDark: String
  val themeLight: String
  val themeSystem: String
  val settingsRegionSection: String
  val settingsCountryLabel: String
  val settingsLanguageLabel: String
  val settingsDistanceUnitLabel: String
  val settingsNumeralLabel: String
  val numeralWestern: String
  val numeralArabicIndic: String
  val settingsCurrencyLabel: String
  val settingsDataPrivacySection: String
  val settingsAboutPrivacy: String
  val settingsReopenOnboarding: String
  val aboutTitle: String
  val aboutVersionLabel: String
  val aboutArchitectureTitle: String
  val aboutArchitectureDesc: String
  val aboutPrivacyTitle: String
  val aboutPrivacyBody: String
  val aboutPermissionsTitle: String
  val aboutPermissionsBody: String
  val aboutAnalyticsTitle: String
  val aboutAnalyticsDesc: String
  val aboutAnalyticsConsentLabel: String
  // Common & UX Polish
  val commonDate: String
  val commonCost: String
  val commonNotes: String
  val commonWorkshop: String
  val commonDelete: String
  val commonAdd: String
  val commonFilterAll: String
  val commonOptional: String
  val quickCatalogLabel: String
  val quickPickMake: String
  val quickPickModel: String
  val quickActionLogFuel: String
  val quickActionMaintenance: String
  val quickActionRepairs: String
  val quickActionTires: String
  val quickActionDocuments: String
  val quickActionReminders: String
  val quickActionHealth: String
  val quickActionAi: String
  val quickActionObd: String
  // Maintenance
  val maintTitle: String
  val maintTabSchedule: String
  val maintTabHistory: String
  val maintGroupEngine: String
  val maintGroupTransmission: String
  val maintGroupBrakes: String
  val maintGroupTires: String
  val maintGroupOther: String
  val maintItemEngineOil: String
  val maintItemOilFilter: String
  val maintItemAirFilter: String
  val maintItemCabinFilter: String
  val maintItemSparkPlugs: String
  val maintItemCoolant: String
  val maintItemBelts: String
  val maintItemEngineInspection: String
  val maintItemTransmissionOil: String
  val maintItemTransmissionFilter: String
  val maintItemGearboxInspection: String
  val maintItemBrakePads: String
  val maintItemBrakeDiscs: String
  val maintItemBrakeFluid: String
  val maintItemBrakeInspection: String
  val maintItemTireReplacement: String
  val maintItemTireRotation: String
  val maintItemTirePressure: String
  val maintItemWheelAlignment: String
  val maintItemWheelBalancing: String
  val maintItemTireCondition: String
  val maintItemBattery: String
  val maintItemAc: String
  val maintItemSuspension: String
  val maintItemSteering: String
  val maintItemLights: String
  val maintItemWipers: String
  val maintItemExhaust: String
  val maintItemCustom: String
  val maintLogServiceBtn: String
  val maintConfigureScheduleBtn: String
  val maintIntervalKmLabel: String
  val maintIntervalDaysLabel: String
  val maintLastServiceLabel: String
  val maintNextServiceLabel: String
  val maintPartsUsedLabel: String
  val maintCustomTitleLabel: String
  val maintAttachInvoice: String
  val maintStatusUpcoming: String
  val maintStatusDueSoon: String
  val maintStatusOverdue: String
  val maintStatusUnknown: String
  val maintRecommendationSourceNote: String
  val maintEmptySchedules: String
  val maintEmptyHistory: String
  val maintSavedMsg: String
  // Fuel
  val fuelTitle: String
  val fuelAddLogBtn: String
  val fuelLitersLabel: String
  val fuelPricePerLiterLabel: String
  val fuelTotalAmountLabel: String
  val fuelStationLabel: String
  val fuelFullTankLabel: String
  val fuelPartialRefillLabel: String
  val fuelAvgL100Label: String
  val fuelAvgKmLLabel: String
  val fuelCostPerKmLabel: String
  val fuelMonthlySpendLabel: String
  val fuelYearlySpendLabel: String
  val fuelEstimatedRangeLabel: String
  val fuelTrendTitle: String
  val fuelInsufficientDataNotice: String
  val fuelInconsistencyNotice: String
  val fuelEmptyLogs: String
  val fuelSavedMsg: String
  val fuelInvalidInputErr: String
  // Repairs
  val repairTitle: String
  val repairTabJournal: String
  val repairTabTimeline: String
  val repairAddBtn: String
  val repairProblemLabel: String
  val repairSymptomsLabel: String
  val repairSuspectedCauseLabel: String
  val repairConfirmedDiagnosisLabel: String
  val repairPerformedLabel: String
  val repairPartsLabel: String
  val repairLaborCostLabel: String
  val repairPartsCostLabel: String
  val repairWarrantyUntilLabel: String
  val repairWarrantyNotesLabel: String
  val repairRecurringAlert: String
  val repairEmpty: String
  val repairSavedMsg: String
  // Tires
  val tireTitle: String
  val tireAddBtn: String
  val tireActionReplacement: String
  val tireActionRotation: String
  val tireActionPressureCheck: String
  val tireActionAlignment: String
  val tireActionBalancing: String
  val tireActionInspection: String
  val tireCondGood: String
  val tireCondFair: String
  val tireCondWorn: String
  val tireCondReplaceSoon: String
  val tirePositionLabel: String
  val tireBrandLabel: String
  val tireModelLabel: String
  val tireSizeLabel: String
  val tireDotLabel: String
  val tireTreadMmLabel: String
  val tirePressurePsiLabel: String
  val tireEmpty: String
  val tireSavedMsg: String
  // Documents & Vault
  val docTitle: String
  val docVaultTitle: String
  val docAddBtn: String
  val docCatRegistration: String
  val docCatInspection: String
  val docCatInsurance: String
  val docCatContract: String
  val docCatInvoice: String
  val docCatWarranty: String
  val docCatOther: String
  val docNameLabel: String
  val docNumberLabel: String
  val docIssuerLabel: String
  val docIssueDateLabel: String
  val docExpiryDateLabel: String
  val docAttachPdfOrImage: String
  val docEncryptedBadge: String
  val docPreviewBtn: String
  val docSearchHint: String
  val docEmpty: String
  val docSavedMsg: String
  val docVaultLockedTitle: String
  val docVaultUnlockBtn: String
  val docVaultLockSettingLabel: String
  // Reminders
  val reminderTitle: String
  val reminderAddBtn: String
  val reminderDueDateLabel: String
  val reminderDueOdometerLabel: String
  val reminderRepeatDaysLabel: String
  val reminderRepeatKmLabel: String
  val reminderSnoozeBtn: String
  val reminderCompleteBtn: String
  val reminderCompletedBadge: String
  val reminderSnoozedBadge: String
  val reminderMileageReached: String
  val reminderDueToday: String
  val reminderDaysRemaining: String
  val reminderPermissionBannerTitle: String
  val reminderPermissionBannerAction: String
  val reminderNotifSettingLabel: String
  val reminderEmpty: String
  // Health
  val healthTitle: String
  val healthDisclaimerTitle: String
  val healthDisclaimerBody: String
  val healthStateHealthy: String
  val healthStateAttention: String
  val healthStateOverdue: String
  val healthStateUnknown: String
  val healthAreaMaintenance: String
  val healthAreaOil: String
  val healthAreaTires: String
  val healthAreaBrakes: String
  val healthAreaBattery: String
  val healthAreaInsurance: String
  val healthAreaInspection: String
  val healthAreaDocuments: String
  val healthDetailNoRecords: String
  val healthDetailNoDoc: String
  val healthDetailOk: String
  val healthDetailDueSoon: String
  val healthDetailOverdue: String
  val healthDetailDocValid: String
  val healthDetailDocExpiring: String
  val healthDetailDocExpired: String
  val healthDetailTireWarn: String
  val healthDetailTireCrit: String
  // Expenses & Reports
  val expenseTitle: String
  val expenseAddBtn: String
  val expenseExportCsvBtn: String
  val expenseExportPdfBtn: String
  val expenseExportSuccess: String
  val expenseExportFailed: String
  val expenseTotalLabel: String
  val expenseMonthlyBreakdownTitle: String
  val expenseCategoryBreakdownTitle: String
  val expenseVehicleCompareTitle: String
  val expensePeriodAll: String
  val expensePeriod30d: String
  val expensePeriodYear: String
  val expenseVehicleCol: String
  val expenseCategoryLabelShort: String
  val expenseCatFuel: String
  val expenseCatMaintenance: String
  val expenseCatRepairs: String
  val expenseCatInsurance: String
  val expenseCatInspection: String
  val expenseCatParking: String
  val expenseCatWashing: String
  val expenseCatAccessories: String
  val expenseCatOther: String
  val expenseEmpty: String
  // AI Assistant
  val aiTitle: String
  val aiSubtitle: String
  val aiInputHint: String
  val aiAttachPhoto: String
  val aiSendBtn: String
  val aiThinkingLabel: String
  val aiDisclaimer: String
  val aiQuickPromptCheckEngine: String
  val aiQuickPromptServicePlan: String
  val aiQuickPromptBrakeNoise: String
  // OBD-II
  val obdTitle: String
  val obdSubtitle: String
  val obdPermissionTitle: String
  val obdPermissionAction: String
  val obdScanBtn: String
  val obdDisconnectBtn: String
  val obdReadTelemetryBtn: String
  val obdStatusDisconnected: String
  val obdStatusConnecting: String
  val obdStatusConnected: String
  val obdStatusError: String
  val obdBtDisabledMsg: String
  val obdBtUnsupportedMsg: String
  val obdNoDevicesMsg: String
  val obdGuideTitle: String
  val obdGuideBody: String
  val obdRpmLabel: String
  val obdSpeedLabel: String
  val obdCoolantLabel: String
  val obdIntakeLabel: String
  val obdThrottleLabel: String
  val obdDtcLabel: String
  val obdDtcNone: String
  val obdNotSupportedValue: String
  // Backup & Release
  val backupTitle: String
  val backupExportBtn: String
  val backupImportBtn: String
  val backupPassphraseLabel: String
  val backupSuccessExport: String
  val backupSuccessImport: String
  val backupErrCorrupted: String
  val backupErrWrongPassphrase: String
  val releaseChecklistTitle: String
  // Roadside SOS & Warning Lights
  val sosTitle: String
  val sosSubtitle: String
  val sosTabLights: String
  val sosTabEmergency: String
  val sosTabIncidents: String
  val sosSeverityCritical: String
  val sosSeverityCaution: String
  val sosSeverityInfo: String
  val sosActionPrefix: String
  val sosNumbersTitle: String
  val sosDialBtn: String
  val sosInsuranceCardTitle: String
  val sosNoInsuranceDoc: String
  val sosAddIncidentBtn: String
  val sosIncidentTitleLabel: String
  val sosIncidentLocationLabel: String
  val sosIncidentPartyLabel: String
  val sosIncidentSeverityMinor: String
  val sosIncidentSeverityModerate: String
  val sosIncidentSeveritySevere: String
  val sosIncidentAttachPhoto: String
  val sosIncidentEmpty: String
  val sosIncidentSavedMsg: String
  val sosLightCheckEngineTitle: String
  val sosLightCheckEngineDesc: String
  val sosLightCheckEngineAction: String
  val sosLightOilPressureTitle: String
  val sosLightOilPressureDesc: String
  val sosLightOilPressureAction: String
  val sosLightCoolantTitle: String
  val sosLightCoolantDesc: String
  val sosLightCoolantAction: String
  val sosLightBatteryTitle: String
  val sosLightBatteryDesc: String
  val sosLightBatteryAction: String
  val sosLightBrakeTitle: String
  val sosLightBrakeDesc: String
  val sosLightBrakeAction: String
  val sosLightAbsTitle: String
  val sosLightAbsDesc: String
  val sosLightAbsAction: String
  val sosLightAirbagTitle: String
  val sosLightAirbagDesc: String
  val sosLightAirbagAction: String
  val sosLightTpmsTitle: String
  val sosLightTpmsDesc: String
  val sosLightTpmsAction: String
  val sosLightEpcTitle: String
  val sosLightEpcDesc: String
  val sosLightEpcAction: String
  val sosLightDpfTitle: String
  val sosLightDpfDesc: String
  val sosLightDpfAction: String
  val sosLightEscTitle: String
  val sosLightEscDesc: String
  val sosLightEscAction: String
  val sosLightSteeringTitle: String
  val sosLightSteeringDesc: String
  val sosLightSteeringAction: String
  // Resale Passport
  val passportTitle: String
  val passportSubtitle: String
  val passportExportBtn: String
  val passportMaskIdsLabel: String
  val passportIncludeCostsLabel: String
  val passportIncludeWorkshopsLabel: String
  val passportExportSuccess: String
  val passportExportFailed: String
  // Trips & Pre-Trip Checklist
  val tripTitle: String
  val tripSubtitle: String
  val tripTabLogbook: String
  val tripTabChecklist: String
  val tripAddBtn: String
  val tripTypePersonal: String
  val tripTypeBusiness: String
  val tripTitleLabel: String
  val tripStartOdoLabel: String
  val tripEndOdoLabel: String
  val tripDistanceLabel: String
  val tripFuelLitersLabel: String
  val tripExtraCostsLabel: String
  val tripTotalTripsLabel: String
  val tripBusinessKmLabel: String
  val tripEstCostLabel: String
  val tripExportCsvBtn: String
  val tripEmpty: String
  val tripSavedMsg: String
  val checklistTitle: String
  val checklistSaveRunBtn: String
  val checklistHistoryTitle: String
  val checklistSavedMsg: String
  val checklistItemTires: String
  val checklistItemSpare: String
  val checklistItemOil: String
  val checklistItemCoolant: String
  val checklistItemBrakes: String
  val checklistItemLights: String
  val checklistItemWipers: String
  val checklistItemBattery: String
  val checklistItemDocs: String
  val checklistItemKit: String
  // Smart Scanner
  val scannerTitle: String
  val scannerSubtitle: String
  val scannerPickPhotoBtn: String
  val scannerCameraBtn: String
  val scannerModeReceipt: String
  val scannerModeVin: String
  val scannerScanBtn: String
  val scannerApplyToFuelBtn: String
  val scannerApplyToRegBtn: String
  val scannerDetectedVinLabel: String
  val scannerDetectedTotalLabel: String
  val scannerDetectedLitersLabel: String
  val scannerDetectedPriceLabel: String
  val scannerDetectedOdoLabel: String
  val scannerDetectedStationLabel: String
  val scannerRawTextLabel: String
  val scannerNoMatchMsg: String
  val scannerScanningMsg: String
  // Widget
  val widgetTitle: String
  val widgetPinBtn: String
  val widgetPinSuccess: String
  val widgetPinUnsupported: String
  // Smart Parking Locator & Meter Timer
  val parkingTitle: String
  val parkingSubtitle: String
  val parkingSaveSpotBtn: String
  val parkingCaptureGpsBtn: String
  val parkingClearSpotBtn: String
  val parkingZoneFloorLabel: String
  val parkingMeterMinutesLabel: String
  val parkingNoMeterOption: String
  val parkingRemainingLabel: String
  val parkingExpiredLabel: String
  val parkingOpenMapBtn: String
  val parkingDistanceMetersLabel: String
  val parkingCompassHeadingLabel: String
  val parkingPermissionHint: String
  val parkingEmpty: String
  val parkingSavedMsg: String
  val parkingClearedMsg: String
  // EV / Hybrid Charging Logbook
  val evTitle: String
  val evSubtitle: String
  val evAddSessionBtn: String
  val evChargerTypeLabel: String
  val evChargerAcHome: String
  val evChargerAcPublic: String
  val evChargerDcFast: String
  val evEnergyKwhLabel: String
  val evPricePerKwhLabel: String
  val evStartSocLabel: String
  val evEndSocLabel: String
  val evStationLabel: String
  val evAvgKwh100Label: String
  val evCost100KmLabel: String
  val evPetrolSavingsLabel: String
  val evTotalKwhLabel: String
  val evEmpty: String
  val evSavedMsg: String
  // Seasonal Prep & Cost Forecast
  val forecastTitle: String
  val forecastSubtitle: String
  val forecastTabProjection: String
  val forecastTabSeasonal: String
  val forecastMonthlyKmLabel: String
  val forecastProjected6mLabel: String
  val forecastProjected12mLabel: String
  val forecastFuelPortionLabel: String
  val forecastMaintPortionLabel: String
  val forecastDueServicesLabel: String
  val forecastInsufficientData: String
  val seasonSummerLabel: String
  val seasonWinterLabel: String
  val seasonalSaveBtn: String
  val seasonalSavedMsg: String
  val seasonalSummerAc: String
  val seasonalSummerCoolant: String
  val seasonalSummerTires: String
  val seasonalSummerBattery: String
  val seasonalSummerShadeWipers: String
  val seasonalWinterBattery: String
  val seasonalWinterAntifreeze: String
  val seasonalWinterTires: String
  val seasonalWinterHeaterDefrost: String
  val seasonalWinterWasherEmergency: String
  // Spending Budgets & Alerts
  val budgetTitle: String
  val budgetAddBtn: String
  val budgetLimitLabel: String
  val budgetPeriodMonthly: String
  val budgetPeriodYearly: String
  val budgetScopeAllVehicles: String
  val budgetScopeAllCategories: String
  val budgetSpentLabel: String
  val budgetRemainingLabel: String
  val budgetStatusOnTrack: String
  val budgetStatusApproaching: String
  val budgetStatusExceeded: String
  val budgetAlert80Toggle: String
  val budgetAlert100Toggle: String
  val budgetEmpty: String
  val budgetSavedMsg: String
  val budgetNotifApproachingTitle: String
  val budgetNotifExceededTitle: String
  val budgetDashboardAlertBanner: String
  // Live GPS Trip Recorder
  val liveTripCardTitle: String
  val liveTripStartBtn: String
  val liveTripPauseBtn: String
  val liveTripResumeBtn: String
  val liveTripFinishSaveBtn: String
  val liveTripDiscardBtn: String
  val liveTripElapsedLabel: String
  val liveTripAvgSpeedLabel: String
  val liveTripGpsPointsLabel: String
  val liveTripRecordingBadge: String
  val liveTripPausedBadge: String
  val liveTripWaitingGps: String
  val liveTripDefaultTitle: String
  // Cloud Sync & Multi-Device Backup
  val cloudSyncTitle: String
  val cloudSyncSubtitle: String
  val cloudSyncSignInTitle: String
  val cloudSyncSignInDesc: String
  val cloudSyncSignInBtn: String
  val cloudSyncSignOutBtn: String
  val cloudSyncSignedInAs: String
  val cloudSyncPushBtn: String
  val cloudSyncPullBtn: String
  val cloudSyncLastSyncedLabel: String
  val cloudSyncCloudVehiclesLabel: String
  val cloudSyncCloudRecordsLabel: String
  val cloudSyncDeviceRecordsLabel: String
  val cloudSyncNeverSynced: String
  val cloudSyncPushSuccess: String
  val cloudSyncPullSuccess: String
  val cloudSyncErrCancelled: String
  val cloudSyncErrFailed: String
  val cloudSyncConfirmRestoreTitle: String
  val cloudSyncConfirmRestoreDesc: String
  val cloudSyncConnectedBadge: String
  // Vehicle Comparison & Repair-vs-Keep ROI
  val compareTitle: String
  val compareSubtitle: String
  val compareNeedTwoVehicles: String
  val compareTotalCostLabel: String
  val compareCostPer100Label: String
  val compareEfficiencyLabel: String
  val compareRepairCountLabel: String
  val compareHealthScoreLabel: String
  val compareRepairVsKeepTitle: String
  val compareEstValueLabel: String
  val compareRepairRatioLabel: String
  val compareAdviceKeep: String
  val compareAdviceMonitor: String
  val compareAdviceReplace: String
  val compareLowestCostBadge: String
  val compareBestHealthBadge: String
  // Workshops & Part Warranties
  val workshopTitle: String
  val workshopSubtitle: String
  val workshopTabWorkshops: String
  val workshopTabWarranties: String
  val workshopAddBtn: String
  val workshopEditTitle: String
  val workshopNameLabel: String
  val workshopSpecialtyLabel: String
  val workshopSpecGeneral: String
  val workshopSpecEngine: String
  val workshopSpecElectrical: String
  val workshopSpecTiresBody: String
  val workshopSpecDealership: String
  val workshopPhoneLabel: String
  val workshopAddressLabel: String
  val workshopRatingLabel: String
  val workshopFavoriteToggle: String
  val workshopCallBtn: String
  val workshopMapBtn: String
  val workshopTotalSpentLabel: String
  val workshopVisitCountLabel: String
  val workshopEmpty: String
  val workshopSavedMsg: String
  val warrantyAddBtn: String
  val warrantyPartNameLabel: String
  val warrantyBrandLabel: String
  val warrantyMonthsLabel: String
  val warrantyKmLabel: String
  val warrantyInstalledOdoLabel: String
  val warrantyStatusActive: String
  val warrantyStatusExpiringSoon: String
  val warrantyStatusExpired: String
  val warrantyDaysLeftLabel: String
  val warrantyKmLeftLabel: String
  val warrantyEmpty: String
  val warrantySavedMsg: String
  val warrantyNotifExpiringTitle: String
  // Fines, Tolls & Insurance Claims
  val finesTitle: String
  val finesSubtitle: String
  val finesAddBtn: String
  val finesTypeLabel: String
  val finesTypeTrafficFine: String
  val finesTypeTollFee: String
  val finesTypeInsuranceClaim: String
  val finesStatusLabel: String
  val finesStatusUnpaid: String
  val finesStatusPaid: String
  val finesStatusDisputed: String
  val finesStatusInReview: String
  val finesStatusSettled: String
  val finesRecordTitleLabel: String
  val finesRefNumberLabel: String
  val finesAuthorityLabel: String
  val finesPointsLabel: String
  val finesDueDateDaysLabel: String
  val finesUnpaidTotalLabel: String
  val finesOpenClaimsLabel: String
  val finesMarkPaidBtn: String
  val finesMarkSettledBtn: String
  val finesEmpty: String
  val finesSavedMsg: String
  val finesNotifDueTitle: String
  // Car Bluetooth Auto-Trigger
  val btTriggerSectionTitle: String
  val btTriggerEnableLabel: String
  val btTriggerEnableDesc: String
  val btTriggerSelectDeviceLabel: String
  val btTriggerNoDeviceSelected: String
  val btTriggerClearDevice: String
  val btTriggerNoPairedDevices: String
  val btTriggerPermissionRequired: String
  val btTriggerConnectNotifTitle: String
  val btTriggerConnectNotifBody: String
  val btTriggerDisconnectNotifTitle: String
  val btTriggerDisconnectNotifBody: String
  // Cloud Shared Garage
  val sharedGarageTitle: String
  val sharedGarageSubtitle: String
  val sharedGarageCreateBtn: String
  val sharedGarageJoinBtn: String
  val sharedGarageNameLabel: String
  val sharedGarageVehicleSummaryLabel: String
  val sharedGarageInviteCodeLabel: String
  val sharedGarageCopyInviteBtn: String
  val sharedGarageInviteCopiedMsg: String
  val sharedGarageMembersLabel: String
  val sharedGarageOwnerBadge: String
  val sharedGarageAddLogBtn: String
  val sharedGarageLogTypeLabel: String
  val sharedGarageLogVehicleLabel: String
  val sharedGarageLogTitleLabel: String
  val sharedGarageLogOdoLabel: String
  val sharedGarageLogCostLabel: String
  val sharedGarageLeaveBtn: String
  val sharedGarageDeleteBtn: String
  val sharedGarageConfirmLeaveTitle: String
  val sharedGarageConfirmDeleteTitle: String
  val sharedGarageEmpty: String
  val sharedGarageLogsEmpty: String
  val sharedGarageInvalidCodeErr: String
  val sharedGarageJoinedMsg: String
  val sharedGarageCreatedMsg: String

  fun fuelLabel(fuelType: FuelType): String = when (fuelType) {
    FuelType.PETROL -> fuelPetrol
    FuelType.DIESEL -> fuelDiesel
    FuelType.HYBRID -> fuelHybrid
    FuelType.PLUG_IN_HYBRID -> fuelPlugInHybrid
    FuelType.ELECTRIC -> fuelElectric
  }

  fun transmissionLabel(transmission: TransmissionType): String = when (transmission) {
    TransmissionType.AUTOMATIC -> transAutomatic
    TransmissionType.MANUAL -> transManual
    TransmissionType.CVT -> transCvt
    TransmissionType.DCT -> transDct
    TransmissionType.SINGLE_SPEED -> transSingleSpeed
  }

  fun themeLabel(mode: ThemeMode): String = when (mode) {
    ThemeMode.DARK -> themeDark
    ThemeMode.LIGHT -> themeLight
    ThemeMode.SYSTEM -> themeSystem
  }

  fun countryLabel(region: CountryRegion): String = when (region) {
    CountryRegion.GLOBAL -> countryGlobal
    CountryRegion.AZERBAIJAN -> countryAzerbaijan
    CountryRegion.TURKEY -> countryTurkey
    CountryRegion.SAUDI_ARABIA -> countrySaudiArabia
    CountryRegion.UAE -> countryUae
    CountryRegion.QATAR -> countryQatar
    CountryRegion.KUWAIT -> countryKuwait
    CountryRegion.EUROPE -> countryEurope
    CountryRegion.UNITED_KINGDOM -> countryUk
    CountryRegion.UNITED_STATES -> countryUs
    CountryRegion.RUSSIA -> countryRussia
  }

  fun distanceUnitLabel(unit: DistanceUnit): String = when (unit) {
    DistanceUnit.KM -> distanceKmLabel
    DistanceUnit.MILES -> distanceMilesLabel
  }

  fun documentComplianceDescription(region: CountryRegion): String = when (region) {
    CountryRegion.GLOBAL -> docDescGlobal
    CountryRegion.AZERBAIJAN -> docDescAzerbaijan
    CountryRegion.TURKEY -> docDescTurkey
    CountryRegion.SAUDI_ARABIA -> docDescSaudi
    CountryRegion.UAE -> docDescUae
    CountryRegion.QATAR, CountryRegion.KUWAIT -> docDescQatarKuwait
    CountryRegion.EUROPE -> docDescEurope
    CountryRegion.UNITED_KINGDOM -> docDescUk
    CountryRegion.UNITED_STATES -> docDescUs
    CountryRegion.RUSSIA -> docDescRussia
  }

  fun maintenanceGroupLabel(group: MaintenanceGroup): String = when (group) {
    MaintenanceGroup.ENGINE -> maintGroupEngine
    MaintenanceGroup.TRANSMISSION -> maintGroupTransmission
    MaintenanceGroup.BRAKES -> maintGroupBrakes
    MaintenanceGroup.TIRES -> maintGroupTires
    MaintenanceGroup.OTHER -> maintGroupOther
  }

  fun maintenanceItemLabel(type: MaintenanceItemType): String = when (type) {
    MaintenanceItemType.ENGINE_OIL -> maintItemEngineOil
    MaintenanceItemType.OIL_FILTER -> maintItemOilFilter
    MaintenanceItemType.AIR_FILTER -> maintItemAirFilter
    MaintenanceItemType.CABIN_FILTER -> maintItemCabinFilter
    MaintenanceItemType.SPARK_PLUGS -> maintItemSparkPlugs
    MaintenanceItemType.COOLANT -> maintItemCoolant
    MaintenanceItemType.BELTS -> maintItemBelts
    MaintenanceItemType.ENGINE_INSPECTION -> maintItemEngineInspection
    MaintenanceItemType.TRANSMISSION_OIL -> maintItemTransmissionOil
    MaintenanceItemType.TRANSMISSION_FILTER -> maintItemTransmissionFilter
    MaintenanceItemType.GEARBOX_INSPECTION -> maintItemGearboxInspection
    MaintenanceItemType.BRAKE_PADS -> maintItemBrakePads
    MaintenanceItemType.BRAKE_DISCS -> maintItemBrakeDiscs
    MaintenanceItemType.BRAKE_FLUID -> maintItemBrakeFluid
    MaintenanceItemType.BRAKE_INSPECTION -> maintItemBrakeInspection
    MaintenanceItemType.TIRE_REPLACEMENT -> maintItemTireReplacement
    MaintenanceItemType.TIRE_ROTATION -> maintItemTireRotation
    MaintenanceItemType.TIRE_PRESSURE_CHECK -> maintItemTirePressure
    MaintenanceItemType.WHEEL_ALIGNMENT -> maintItemWheelAlignment
    MaintenanceItemType.WHEEL_BALANCING -> maintItemWheelBalancing
    MaintenanceItemType.TIRE_CONDITION -> maintItemTireCondition
    MaintenanceItemType.BATTERY -> maintItemBattery
    MaintenanceItemType.AC_MAINTENANCE -> maintItemAc
    MaintenanceItemType.SUSPENSION -> maintItemSuspension
    MaintenanceItemType.STEERING -> maintItemSteering
    MaintenanceItemType.LIGHTS -> maintItemLights
    MaintenanceItemType.WIPERS -> maintItemWipers
    MaintenanceItemType.EXHAUST -> maintItemExhaust
    MaintenanceItemType.CUSTOM -> maintItemCustom
  }

  fun scheduleStatusLabel(status: ScheduleStatus): String = when (status) {
    ScheduleStatus.UPCOMING -> maintStatusUpcoming
    ScheduleStatus.DUE_SOON -> maintStatusDueSoon
    ScheduleStatus.OVERDUE -> maintStatusOverdue
    ScheduleStatus.UNKNOWN -> maintStatusUnknown
  }

  fun tireActionLabel(action: TireActionType): String = when (action) {
    TireActionType.REPLACEMENT -> tireActionReplacement
    TireActionType.ROTATION -> tireActionRotation
    TireActionType.PRESSURE_CHECK -> tireActionPressureCheck
    TireActionType.ALIGNMENT -> tireActionAlignment
    TireActionType.BALANCING -> tireActionBalancing
    TireActionType.INSPECTION -> tireActionInspection
  }

  fun tireConditionLabel(status: TireConditionStatus): String = when (status) {
    TireConditionStatus.GOOD -> tireCondGood
    TireConditionStatus.FAIR -> tireCondFair
    TireConditionStatus.WORN -> tireCondWorn
    TireConditionStatus.REPLACE_SOON -> tireCondReplaceSoon
  }

  fun documentCategoryLabel(category: DocumentCategory): String = when (category) {
    DocumentCategory.REGISTRATION -> docCatRegistration
    DocumentCategory.INSPECTION -> docCatInspection
    DocumentCategory.INSURANCE -> docCatInsurance
    DocumentCategory.PURCHASE_CONTRACT -> docCatContract
    DocumentCategory.REPAIR_INVOICE -> docCatInvoice
    DocumentCategory.WARRANTY -> docCatWarranty
    DocumentCategory.OTHER -> docCatOther
  }

  fun expenseCategoryLabel(category: ExpenseCategory): String = when (category) {
    ExpenseCategory.FUEL -> expenseCatFuel
    ExpenseCategory.MAINTENANCE -> expenseCatMaintenance
    ExpenseCategory.REPAIRS -> expenseCatRepairs
    ExpenseCategory.INSURANCE -> expenseCatInsurance
    ExpenseCategory.INSPECTION -> expenseCatInspection
    ExpenseCategory.PARKING -> expenseCatParking
    ExpenseCategory.WASHING -> expenseCatWashing
    ExpenseCategory.ACCESSORIES -> expenseCatAccessories
    ExpenseCategory.OTHER -> expenseCatOther
  }

  fun healthStateLabel(state: HealthState): String = when (state) {
    HealthState.HEALTHY -> healthStateHealthy
    HealthState.ATTENTION_REQUIRED -> healthStateAttention
    HealthState.OVERDUE -> healthStateOverdue
    HealthState.UNKNOWN -> healthStateUnknown
  }

  fun healthAreaLabel(area: HealthArea): String = when (area) {
    HealthArea.MAINTENANCE -> healthAreaMaintenance
    HealthArea.OIL -> healthAreaOil
    HealthArea.TIRES -> healthAreaTires
    HealthArea.BRAKES -> healthAreaBrakes
    HealthArea.BATTERY -> healthAreaBattery
    HealthArea.INSURANCE -> healthAreaInsurance
    HealthArea.INSPECTION -> healthAreaInspection
    HealthArea.DOCUMENTS -> healthAreaDocuments
  }

  fun healthDetailLabel(detailKey: String): String = when (detailKey) {
    "no_records" -> healthDetailNoRecords
    "no_document" -> healthDetailNoDoc
    "records_up_to_date" -> healthDetailOk
    "schedule_due_soon" -> healthDetailDueSoon
    "schedule_overdue" -> healthDetailOverdue
    "document_valid", "document_stored_no_expiry" -> healthDetailDocValid
    "document_expiring_soon" -> healthDetailDocExpiring
    "document_expired" -> healthDetailDocExpired
    "tire_attention" -> healthDetailTireWarn
    "tire_replace_critical" -> healthDetailTireCrit
    else -> healthDetailNoRecords
  }

  fun warningSeverityLabel(severity: WarningSeverity): String = when (severity) {
    WarningSeverity.CRITICAL_STOP -> sosSeverityCritical
    WarningSeverity.CAUTION_SERVICE -> sosSeverityCaution
    WarningSeverity.INFO_ADVISORY -> sosSeverityInfo
  }

  fun warningLightTitle(id: String): String = when (id) {
    "check_engine" -> sosLightCheckEngineTitle
    "oil_pressure" -> sosLightOilPressureTitle
    "coolant_temp" -> sosLightCoolantTitle
    "battery" -> sosLightBatteryTitle
    "brake_system" -> sosLightBrakeTitle
    "abs" -> sosLightAbsTitle
    "airbag" -> sosLightAirbagTitle
    "tpms" -> sosLightTpmsTitle
    "epc" -> sosLightEpcTitle
    "dpf" -> sosLightDpfTitle
    "esc" -> sosLightEscTitle
    "steering" -> sosLightSteeringTitle
    else -> sosLightCheckEngineTitle
  }

  fun warningLightDesc(id: String): String = when (id) {
    "check_engine" -> sosLightCheckEngineDesc
    "oil_pressure" -> sosLightOilPressureDesc
    "coolant_temp" -> sosLightCoolantDesc
    "battery" -> sosLightBatteryDesc
    "brake_system" -> sosLightBrakeDesc
    "abs" -> sosLightAbsDesc
    "airbag" -> sosLightAirbagDesc
    "tpms" -> sosLightTpmsDesc
    "epc" -> sosLightEpcDesc
    "dpf" -> sosLightDpfDesc
    "esc" -> sosLightEscDesc
    "steering" -> sosLightSteeringDesc
    else -> sosLightCheckEngineDesc
  }

  fun warningLightAction(id: String): String = when (id) {
    "check_engine" -> sosLightCheckEngineAction
    "oil_pressure" -> sosLightOilPressureAction
    "coolant_temp" -> sosLightCoolantAction
    "battery" -> sosLightBatteryAction
    "brake_system" -> sosLightBrakeAction
    "abs" -> sosLightAbsAction
    "airbag" -> sosLightAirbagAction
    "tpms" -> sosLightTpmsAction
    "epc" -> sosLightEpcAction
    "dpf" -> sosLightDpfAction
    "esc" -> sosLightEscAction
    "steering" -> sosLightSteeringAction
    else -> sosLightCheckEngineAction
  }

  fun tripTypeLabel(type: TripType): String = when (type) {
    TripType.PERSONAL -> tripTypePersonal
    TripType.BUSINESS -> tripTypeBusiness
  }

  fun incidentSeverityLabel(severity: IncidentSeverity): String = when (severity) {
    IncidentSeverity.MINOR -> sosIncidentSeverityMinor
    IncidentSeverity.MODERATE -> sosIncidentSeverityModerate
    IncidentSeverity.SEVERE -> sosIncidentSeveritySevere
  }

  fun checklistItemLabel(key: String): String = when (key) {
    "tires" -> checklistItemTires
    "spare" -> checklistItemSpare
    "oil" -> checklistItemOil
    "coolant" -> checklistItemCoolant
    "brakes" -> checklistItemBrakes
    "lights" -> checklistItemLights
    "wipers" -> checklistItemWipers
    "battery" -> checklistItemBattery
    "docs" -> checklistItemDocs
    "kit" -> checklistItemKit
    else -> key
  }

  fun chargerTypeLabel(type: ChargerType): String = when (type) {
    ChargerType.AC_HOME -> evChargerAcHome
    ChargerType.AC_PUBLIC -> evChargerAcPublic
    ChargerType.DC_FAST -> evChargerDcFast
  }

  fun prepSeasonLabel(season: PrepSeason): String = when (season) {
    PrepSeason.SUMMER -> seasonSummerLabel
    PrepSeason.WINTER -> seasonWinterLabel
  }

  fun seasonalItemLabel(season: PrepSeason, key: String): String = when (season) {
    PrepSeason.SUMMER -> when (key) {
      "ac" -> seasonalSummerAc
      "coolant" -> seasonalSummerCoolant
      "tires" -> seasonalSummerTires
      "battery" -> seasonalSummerBattery
      "wipers" -> seasonalSummerShadeWipers
      else -> key
    }
    PrepSeason.WINTER -> when (key) {
      "battery" -> seasonalWinterBattery
      "antifreeze" -> seasonalWinterAntifreeze
      "tires" -> seasonalWinterTires
      "defrost" -> seasonalWinterHeaterDefrost
      "kit" -> seasonalWinterWasherEmergency
      else -> key
    }
  }

  fun budgetPeriodLabel(period: BudgetPeriod): String = when (period) {
    BudgetPeriod.MONTHLY -> budgetPeriodMonthly
    BudgetPeriod.YEARLY -> budgetPeriodYearly
  }

  fun budgetAlertLabel(status: BudgetAlertStatus): String = when (status) {
    BudgetAlertStatus.ON_TRACK -> budgetStatusOnTrack
    BudgetAlertStatus.APPROACHING_80 -> budgetStatusApproaching
    BudgetAlertStatus.EXCEEDED_100 -> budgetStatusExceeded
  }

  fun repairVsKeepAdviceLabel(advice: RepairVsKeepAdvice): String = when (advice) {
    RepairVsKeepAdvice.KEEP_HEALTHY -> compareAdviceKeep
    RepairVsKeepAdvice.MONITOR_COSTS -> compareAdviceMonitor
    RepairVsKeepAdvice.CONSIDER_REPLACEMENT -> compareAdviceReplace
  }

  fun workshopSpecialtyLabel(specialty: WorkshopSpecialty): String = when (specialty) {
    WorkshopSpecialty.GENERAL -> workshopSpecGeneral
    WorkshopSpecialty.ENGINE -> workshopSpecEngine
    WorkshopSpecialty.ELECTRICAL -> workshopSpecElectrical
    WorkshopSpecialty.TIRES_BODY -> workshopSpecTiresBody
    WorkshopSpecialty.DEALERSHIP -> workshopSpecDealership
  }

  fun warrantyStatusLabel(status: WarrantyStatus): String = when (status) {
    WarrantyStatus.ACTIVE -> warrantyStatusActive
    WarrantyStatus.EXPIRING_SOON -> warrantyStatusExpiringSoon
    WarrantyStatus.EXPIRED -> warrantyStatusExpired
  }

  fun violationTypeLabel(type: ViolationRecordType): String = when (type) {
    ViolationRecordType.TRAFFIC_FINE -> finesTypeTrafficFine
    ViolationRecordType.TOLL_FEE -> finesTypeTollFee
    ViolationRecordType.INSURANCE_CLAIM -> finesTypeInsuranceClaim
  }

  fun violationStatusLabel(status: ViolationRecordStatus): String = when (status) {
    ViolationRecordStatus.UNPAID -> finesStatusUnpaid
    ViolationRecordStatus.PAID -> finesStatusPaid
    ViolationRecordStatus.DISPUTED -> finesStatusDisputed
    ViolationRecordStatus.IN_REVIEW -> finesStatusInReview
    ViolationRecordStatus.SETTLED -> finesStatusSettled
  }

  // Stage 11: Search, Inspection Checklist, Tech Specs, Driving Pace, Quick Voice Log & Custom Quick Actions
  val unitLiters: String
  val commonOdometer: String
  val expenseTotalTitle: String
  val analyticsTripsSummaryLabel: String
  val paceCardTitle: String
  val paceWeeklyLabel: String
  val paceMonthlyLabel: String
  val paceNotifDueSoonTitle: String
  val voiceLogBtn: String
  val voiceLogHint: String
  val voiceLogSavedMsg: String
  val quickActionsCustomizeBtn: String
  val quickActionsResetBtn: String
  val searchTitle: String
  val searchPlaceholder: String
  val searchEmpty: String
  val searchNoResults: String
  val searchCatAll: String
  val searchCatExpenses: String
  val searchCatWarranty: String
  val inspectionTitle: String
  val inspectionReportTitleLabel: String
  val inspectionPartyLabel: String
  val inspectionScoreLabel: String
  val inspectionStatusLabel: String
  val inspectionStatusPass: String
  val inspectionStatusAttention: String
  val inspectionStatusFail: String
  val inspectionVerdictReady: String
  val inspectionVerdictNegotiate: String
  val inspectionVerdictRisky: String
  val inspectionExportPdfBtn: String
  val inspectionExportSuccess: String
  val inspectionSavedHistoryTitle: String
  val inspectionEmptyHistory: String
  val inspectionSavedMsg: String
  val inspectionCatExterior: String
  val inspectionCatEngineFluids: String
  val inspectionCatDrivetrain: String
  val inspectionCatTiresBrakes: String
  val inspectionCatInteriorElectrical: String
  val inspectionCatDocuments: String
  val inspExtPaintPanels: String
  val inspExtFrameWelds: String
  val inspExtRustUnderbody: String
  val inspExtGlassLights: String
  val inspExtMirrorsWipers: String
  val inspEngColdStart: String
  val inspEngIdleSound: String
  val inspEngOilCap: String
  val inspEngLeaks: String
  val inspEngExhaustSmoke: String
  val inspDrvGearShifts: String
  val inspDrvClutchAwd: String
  val inspDrvShocksKnocks: String
  val inspDrvSteeringPlay: String
  val inspDrvAlignmentPull: String
  val inspTbTreadWear: String
  val inspTbBrakePadsRotors: String
  val inspTbHandbrake: String
  val inspTbAbsVibration: String
  val inspTbSpareTools: String
  val inspIntWarningLights: String
  val inspIntObdScan: String
  val inspIntAcHeater: String
  val inspIntWindowsLocks: String
  val inspIntSeatsOdometerWear: String
  val inspDocVinMatch: String
  val inspDocTitleLiens: String
  val inspDocServiceHistory: String
  val inspDocKeysSpare: String
  val inspDocRecallFines: String
  val techSpecTitle: String
  val techSpecEmpty: String
  val techSpecEditBtn: String
  val techSpecCopyBtn: String
  val techSpecCopiedMsg: String
  val techSpecSavedMsg: String
  val techSpecOilViscosity: String
  val techSpecOilCapacity: String
  val techSpecCoolant: String
  val techSpecBrakeFluid: String
  val techSpecTirePsiFront: String
  val techSpecTirePsiRear: String
  val techSpecBoltPattern: String
  val techSpecWipers: String
  val techSpecHeadlight: String
  val techSpecBattery: String
  val techSpecSparkPlug: String
  val techSpecFilters: String

  // Stage 12: Assembly Country, Driven Distance & Localized Model Advisory
  val quickPickYear: String
  val regAssemblyCountry: String
  val regAssemblyProductionBadge: String
  val regAssemblyMultiCountryHint: String
  val dashboardLoggedDrivenLabel: String
  val advisoryCardTitle: String
  val advisoryOriginSpecTitle: String
  val advisoryKnownIssuesTitle: String
  val advisoryAttentionPointsTitle: String
  val advisoryRiskLow: String
  val advisoryRiskModerate: String
  val advisoryRiskHigh: String
  val advisoryAiDeepAuditBtn: String
  val advisoryAiDeepAuditTitle: String
  val commonCollapse: String
  val commonExpand: String
  val originCountryJapan: String
  val originCountryGermany: String
  val originCountryUsa: String
  val originCountrySouthKorea: String
  val originCountryTurkey: String
  val originCountryChina: String
  val originCountryUk: String
  val originCountryFrance: String
  val originCountryItaly: String
  val originCountrySweden: String
  val originCountryCzechia: String
  val originCountrySlovakia: String
  val originCountrySpain: String
  val originCountryMexico: String
  val originCountryCanada: String
  val originCountryThailand: String
  val originCountryRussia: String
  val originCountryHungary: String
  val originCountryIndia: String
  val originCountrySouthAfrica: String
  val originCountryOther: String
  val regModelSpecsTitle: String
  val regBodyStyleLabel: String
  val regHorsepowerLabel: String
  val regDrivetrainLabel: String
  val regTireSizesLabel: String

  // Stage 13: Auto Care, Oil Intervals & Symptom Diagnostics Guide
  val guideTitle: String
  val guideSubtitle: String
  val guideTabAttention: String
  val guideTabOilIntervals: String
  val guideTabSymptoms: String
  val guideSearchHint: String
  val guideMyVehicleOilTitle: String
  val guideEngineOilLabel: String
  val guideGearboxOilLabel: String
  val guideOilSpecLabel: String
  val guideWhyMattersLabel: String
  val guideBuyerTipLabel: String
  val guideMeaningLabel: String
  val guideActionLabel: String
  val guideUrgencyStop: String
  val guideUrgencySoon: String
  val guideUrgencyMonitor: String
  val guideCatAll: String
  val guideCatEngine: String
  val guideCatSmoke: String
  val guideCatTrans: String
  val guideCatSuspension: String
  val guideCatBrakes: String
  val guideCatCooling: String
  val guideCatElectrical: String
  val guideOpenBtn: String
  val guideCoveredModelsLabel: String

  // Stage 14: Visual Atlas, Camera Light/Damage AI, Model Inspection & Drive Voice Lab
  val guideTabVisualAtlas: String
  val atlasCatTires: String
  val atlasCatBrakes: String
  val atlasCatSparkPlugs: String
  val atlasCatFluids: String
  val scannerModeDashboardLight: String
  val scannerModeDamage: String
  val scannerSafeToDrive: String
  val scannerStopCarNow: String
  val scannerLikelyCausesLabel: String
  val scannerNextChecksLabel: String
  val scannerWorkshopCheckLabel: String
  val scannerVisualLimitHint: String
  val scannerCameraDiagnoseBtn: String
  val inspCatModelSpecific: String
  val inspInspectOtherCarToggle: String
  val inspMyGarageCarToggle: String
  val inspCandidateSetupTitle: String
  val voiceLabTitle: String
  val voiceLabSubtitle: String
  val voiceTapToSpeakBtn: String
  val voiceListeningNow: String
  val voiceReadAloudLabel: String
  val soundMeterTitle: String
  val soundStartMeasureBtn: String
  val soundStopMeasureBtn: String
  val soundAnalyzeWithAiBtn: String
  val soundLevelLabel: String
  val soundDominantFreqLabel: String
  val soundKnockSpikesLabel: String
  val soundPermissionRequired: String
  val voiceSpeechUnavailable: String
  // Stage 15: Precision Upgrades
  val soundModeIdle: String
  val soundModeRev: String
  val soundModeDrive: String
  val soundModeHood: String
  val soundBandKnockLabel: String
  val soundBandChainLabel: String
  val soundBandWhineLabel: String
  val soundBandSquealLabel: String
  val voiceQuickLogExecuteBtn: String
  val scannerContextNoteLabel: String
  val scannerConfidenceLabel: String
  val scannerCombinedFaultLabel: String
  val scannerUrgencyWindowLabel: String
  val scannerSaveIncidentBtn: String
  val scannerSavedIncidentMsg: String
  val inspCriticalRedFlagsLabel: String
  val inspDealBreakerAlert: String
  val inspNegotiationDiscountLabel: String
  val inspAiVerdictBtn: String
  val atlasCriticalOnlyFilter: String
  val atlasLimitThresholdLabel: String
  val atlasScanWithCameraBtn: String
  // Stage 16: OBD-II Pro Lab & Tire Safety Decoder
  val obdBatteryVoltageLabel: String
  val obdEngineLoadLabel: String
  val obdStftLabel: String
  val obdLtftLabel: String
  val obdDtcLookupTitle: String
  val obdDtcInputHint: String
  val obdDtcDecodeBtn: String
  val obdAiDiagnoseBtn: String
  val obdSaveIncidentBtn: String
  val obdSavedIncidentMsg: String
  val obdAutoPollLabel: String
  val obdClearDtcBtn: String
  val obdClearDtcConfirmMsg: String
  val obdClearedDtcMsg: String
  val tireDotDecoderTitle: String
  val tireDotDecoderHint: String
  val tireAgeLabel: String
  val tireSafetySafe: String
  val tireSafetyAging: String
  val tireSafetyReplace: String
  val aiModelRiskChipPrefix: String
  // Stage 17: Max Power Cross-Module Upgrades
  val healthScoreLabel: String
  val healthAiBriefingBtn: String
  val healthModelRisksLabel: String
  val fuelLatestFillLabel: String
  val fuelAnomalySpikeAlert: String
  val fuelEconomyImprovedBadge: String
  val maintModelSpecCardTitle: String
  val maintAiPlanBtn: String
  val repairAiPatternBtn: String
  val repairTotalSummaryLabel: String
  val scannerAiReceiptBtn: String
  val voiceQuickRepairSavedType: String
  // Stage 18: OEM Parts, OBD Safety HUD, Seasonal Climate Guard & Resale Readiness
  val guideTabOemParts: String
  val guideOemOilFilterLabel: String
  val guideOemAirFilterLabel: String
  val guideOemCabinFilterLabel: String
  val guideOemSparkPlugLabel: String
  val guideOemBatteryLabel: String
  val guideOemWiperLabel: String
  val guideOemAiLookupBtn: String
  val obdHudToggleBtn: String
  val obdAudibleAlarmLabel: String
  val obdSafeTelemetryBadge: String
  val obdAlertOverheatCritical: String
  val obdAlertVoltageIssue: String
  val obdAlertFuelTrimIssue: String
  val seasonalGuardTitle: String
  val seasonRainLabel: String
  val passportReadinessScoreLabel: String
  val passportShareSummaryBtn: String
  // Stage 19: Forecast AI, Expense Insights, Trip Efficiency & Fleet AI Verdict
  val forecastAiOptimizerBtn: String
  val forecastAnnualRepairAvgLabel: String
  val forecastCostPerKmLabel: String
  val expenseMonthlyAvgLabel: String
  val expenseTopDriverLabel: String
  val expenseCostPerKmLabel: String
  val expenseBudgetOverrunWarn: String
  val tripAvgEconomyLabel: String
  val tripCostPerKmLabel: String
  val tripEfficiencyBadge: String
  val compareAiVerdictBtn: String
  val compareMostEfficientBadge: String
  // Stage 20: Quote Auditor, Car Mode HUD & Smart Tire Rotation Planner
  val quoteAuditTabTitle: String
  val quoteAuditInputLabel: String
  val quoteAuditPickPhotoBtn: String
  val quoteAuditAnalyzeBtn: String
  val quoteAuditPhotoAttached: String
  val carModeTitle: String
  val carModeSubtitle: String
  val carModeTtsToggleLabel: String
  val carModeSpeakStatusBtn: String
  val carModeGpsSpeedLabel: String
  val carModeLiveTripBtn: String
  val tireRotationPlannerTitle: String
  val tireSeasonAdvisorLabel: String
  val tireKmSinceRotationLabel: String
  val tireRotationIntervalHint: String
  val tireQuickLogRotationBtn: String
  val tireRotationDueBadge: String
  val tireRotationLoggedMsg: String
  // Stage 21: Complete HUD & Tire i18n coverage
  val carModeRpmLabel: String
  val carModeCoolantLabel: String
  val carModeVoltLabel: String
  val tireRotationAllWheelsLabel: String

  fun searchCategoryLabel(category: SearchResultCategory): String = when (category) {
    SearchResultCategory.ALL -> searchCatAll
    SearchResultCategory.MAINTENANCE -> maintTitle
    SearchResultCategory.FUEL -> fuelTitle
    SearchResultCategory.REPAIR -> repairTitle
    SearchResultCategory.TIRE -> tireTitle
    SearchResultCategory.EXPENSE -> searchCatExpenses
    SearchResultCategory.FINES -> finesTitle
    SearchResultCategory.WARRANTY -> searchCatWarranty
    SearchResultCategory.WORKSHOP -> workshopTitle
    SearchResultCategory.DOCUMENT -> docVaultTitle
    SearchResultCategory.TRIP -> tripTitle
    SearchResultCategory.EV -> evTitle
    SearchResultCategory.INSPECTION -> inspectionTitle
  }

  fun inspectionCategoryLabel(category: InspectionChecklistCategory): String = when (category) {
    InspectionChecklistCategory.EXTERIOR -> inspectionCatExterior
    InspectionChecklistCategory.ENGINE_FLUIDS -> inspectionCatEngineFluids
    InspectionChecklistCategory.DRIVETRAIN_SUSPENSION -> inspectionCatDrivetrain
    InspectionChecklistCategory.TIRES_BRAKES -> inspectionCatTiresBrakes
    InspectionChecklistCategory.INTERIOR_ELECTRICAL -> inspectionCatInteriorElectrical
    InspectionChecklistCategory.DOCUMENTS -> inspectionCatDocuments
  }

  fun inspectionStatusLabel(status: InspectionStatus): String = when (status) {
    InspectionStatus.PASS -> inspectionStatusPass
    InspectionStatus.ATTENTION -> inspectionStatusAttention
    InspectionStatus.FAIL -> inspectionStatusFail
  }

  fun inspectionItemLabel(key: String): String = when (key) {
    "ext_paint_panels" -> inspExtPaintPanels
    "ext_frame_welds" -> inspExtFrameWelds
    "ext_rust_underbody" -> inspExtRustUnderbody
    "ext_glass_lights" -> inspExtGlassLights
    "ext_mirrors_wipers" -> inspExtMirrorsWipers
    "eng_cold_start" -> inspEngColdStart
    "eng_idle_sound" -> inspEngIdleSound
    "eng_oil_cap" -> inspEngOilCap
    "eng_leaks" -> inspEngLeaks
    "eng_exhaust_smoke" -> inspEngExhaustSmoke
    "drv_gear_shifts" -> inspDrvGearShifts
    "drv_clutch_awd" -> inspDrvClutchAwd
    "drv_shocks_knocks" -> inspDrvShocksKnocks
    "drv_steering_play" -> inspDrvSteeringPlay
    "drv_alignment_pull" -> inspDrvAlignmentPull
    "tb_tread_wear" -> inspTbTreadWear
    "tb_brake_pads_rotors" -> inspTbBrakePadsRotors
    "tb_handbrake" -> inspTbHandbrake
    "tb_abs_vibration" -> inspTbAbsVibration
    "tb_spare_tools" -> inspTbSpareTools
    "int_warning_lights" -> inspIntWarningLights
    "int_obd_scan" -> inspIntObdScan
    "int_ac_heater" -> inspIntAcHeater
    "int_windows_locks" -> inspIntWindowsLocks
    "int_seats_odometer_wear" -> inspIntSeatsOdometerWear
    "doc_vin_match" -> inspDocVinMatch
    "doc_title_liens" -> inspDocTitleLiens
    "doc_service_history" -> inspDocServiceHistory
    "doc_keys_spare" -> inspDocKeysSpare
    "doc_recall_fines" -> inspDocRecallFines
    else -> key
  }

  /** Localized label for a stored engine type (preset keys or legacy text); unknown text is returned as-is. */
  fun engineTypeLabel(stored: String): String {
    val preset = com.nibrascode.araba.data.catalog.EngineTypePresets.normalize(stored) ?: return stored
    val lang = when (originCountryJapan) {
      "Yaponiya" -> 1
      "Japonya" -> 2
      "Япония" -> 3
      "اليابان" -> 4
      else -> 0
    }
    fun l(en: String, az: String, tr: String, ru: String, ar: String) = extraLabels[en] ?: when (lang) {
      1 -> az
      2 -> tr
      3 -> ru
      4 -> ar
      else -> en
    }
    return when (preset) {
      com.nibrascode.araba.data.catalog.EngineTypePresets.PETROL -> l("Petrol", "Benzin", "Benzin", "Бензин", "بنزين")
      com.nibrascode.araba.data.catalog.EngineTypePresets.TURBO_PETROL -> l("Turbo petrol", "Turbo benzin", "Turbo benzin", "Бензин с турбо", "بنزين تيربو")
      com.nibrascode.araba.data.catalog.EngineTypePresets.DIESEL -> l("Diesel", "Dizel", "Dizel", "Дизель", "ديزل")
      com.nibrascode.araba.data.catalog.EngineTypePresets.HYBRID -> l("Hybrid", "Hibrid", "Hibrit", "Гибрид", "هجين")
      com.nibrascode.araba.data.catalog.EngineTypePresets.PLUG_IN_HYBRID -> l("Plug-in hybrid", "Plug-in hibrid", "Plug-in hibrit", "Подзаряжаемый гибрид", "هجين قابل للشحن")
      com.nibrascode.araba.data.catalog.EngineTypePresets.ELECTRIC -> l("Electric", "Elektrik", "Elektrikli", "Электрический", "كهربائي")
      com.nibrascode.araba.data.catalog.EngineTypePresets.PETROL_LPG -> l("Petrol + LPG", "Benzin + qaz (LPG)", "Benzin + LPG", "Бензин + газ (LPG)", "بنزين + غاز (LPG)")
      com.nibrascode.araba.data.catalog.EngineTypePresets.PETROL_CNG -> l("Petrol + CNG", "Benzin + CNG", "Benzin + CNG", "Бензин + метан (CNG)", "بنزين + غاز طبيعي (CNG)")
      else -> stored
    }
  }

  /** "Other / type manually" entry of the engine type picker. */
  fun engineTypeOtherLabel(): String = extraLabels["Other (type manually)"] ?: when (originCountryJapan) {
    "Yaponiya" -> "Digər (əllə yaz)"
    "Japonya" -> "Diğer (elle yaz)"
    "Япония" -> "Другое (ввести вручную)"
    "اليابان" -> "أخرى (إدخال يدوي)"
    else -> "Other (type manually)"
  }

  /** Subtitle for engine variants that come from the catalog for the chosen model. */
  fun engineTypeModelVariantLabel(): String = extraLabels["Engine of this model"] ?: when (originCountryJapan) {
    "Yaponiya" -> "Bu modelin mühərriki"
    "Japonya" -> "Bu modelin motoru"
    "Япония" -> "Двигатель этой модели"
    "اليابان" -> "محرك هذا الطراز"
    else -> "Engine of this model"
  }

  fun assemblyCountryLabel(countryKey: String): String {
    val isAz = originCountryJapan == "Yaponiya"
    val isTr = originCountryJapan == "Japonya"
    val isRu = originCountryJapan == "Япония"
    val isAr = originCountryJapan == "اليابان"
    fun localized(en: String, az: String, tr: String, ru: String, ar: String): String = extraLabels[en] ?: when {
      isAz -> az
      isTr -> tr
      isRu -> ru
      isAr -> ar
      else -> en
    }
    return when (countryKey.trim().lowercase()) {
      "japan" -> originCountryJapan
      "germany" -> originCountryGermany
      "usa", "united states" -> originCountryUsa
      "south korea", "korea" -> originCountrySouthKorea
      "turkey", "türkiye" -> originCountryTurkey
      "china" -> originCountryChina
      "uk", "united kingdom" -> originCountryUk
      "france" -> originCountryFrance
      "italy" -> originCountryItaly
      "sweden" -> originCountrySweden
      "czechia", "czech republic" -> originCountryCzechia
      "slovakia" -> originCountrySlovakia
      "spain" -> originCountrySpain
      "mexico" -> originCountryMexico
      "canada" -> originCountryCanada
      "thailand" -> originCountryThailand
      "russia" -> originCountryRussia
      "hungary" -> originCountryHungary
      "india" -> originCountryIndia
      "south africa" -> originCountrySouthAfrica
      "romania" -> localized("Romania", "Rumıniya", "Romanya", "Румыния", "رومانيا")
      "netherlands" -> localized("Netherlands", "Niderland", "Hollanda", "Нидерланды", "هولندا")
      "morocco" -> localized("Morocco", "Mərakeş", "Fas", "Марокко", "المغرب")
      "indonesia" -> localized("Indonesia", "İndoneziya", "Endonezya", "Индонезия", "إندونيسيا")
      "malaysia" -> localized("Malaysia", "Malayziya", "Malezya", "Малайзия", "ماليزيا")
      "austria" -> localized("Austria", "Avstriya", "Avusturya", "Австрия", "النمسا")
      "belgium" -> localized("Belgium", "Belçika", "Belçika", "Бельгия", "بلجيكا")
      "brazil" -> localized("Brazil", "Braziliya", "Brezilya", "Бразилия", "البرازيل")
      "iran" -> localized("Iran", "İran", "İran", "Иран", "إيران")
      "poland" -> localized("Poland", "Polşa", "Polonya", "Польша", "بولندا")
      "portugal" -> localized("Portugal", "Portuqaliya", "Portekiz", "Португалия", "البرتغال")
      "ukraine" -> localized("Ukraine", "Ukrayna", "Ukrayna", "Украина", "أوكرانيا")
      "uzbekistan" -> localized("Uzbekistan", "Özbəkistan", "Özbekistan", "Узбекистан", "أوزبكستان")
      "vietnam" -> localized("Vietnam", "Vyetnam", "Vietnam", "Вьетнам", "فيتنام")
      "azerbaijan" -> localized("Azerbaijan", "Azərbaycan", "Azerbaycan", "Азербайджан", "أذربيجان")
      "other" -> originCountryOther
      else -> countryKey
    }
  }
}

fun stringsForLanguage(language: AppLanguage): AppStrings = when (language) {
  AppLanguage.ENGLISH -> StringsEn
  AppLanguage.ARABIC -> StringsAr
  AppLanguage.AZERBAIJANI -> StringsAz
  AppLanguage.TURKISH -> StringsTr
  AppLanguage.RUSSIAN -> StringsRu
  AppLanguage.GERMAN -> StringsDe
  AppLanguage.FRENCH -> StringsFr
  AppLanguage.SPANISH -> StringsEs
  AppLanguage.ITALIAN -> StringsIt
  AppLanguage.PORTUGUESE -> StringsPt
  AppLanguage.CHINESE -> StringsZh
  AppLanguage.JAPANESE -> StringsJa
  AppLanguage.KOREAN -> StringsKo
  AppLanguage.PERSIAN -> StringsFa
  AppLanguage.HINDI -> StringsHi
  AppLanguage.UKRAINIAN -> StringsUk
  AppLanguage.POLISH -> StringsPl
  AppLanguage.DUTCH -> StringsNl
  AppLanguage.SWEDISH -> StringsSv
  AppLanguage.NORWEGIAN -> StringsNo
  AppLanguage.DANISH -> StringsDa
  AppLanguage.FINNISH -> StringsFi
  AppLanguage.CZECH -> StringsCs
  AppLanguage.SLOVAK -> StringsSk
  AppLanguage.ROMANIAN -> StringsRo
  AppLanguage.HUNGARIAN -> StringsHu
  AppLanguage.GREEK -> StringsEl
  AppLanguage.BULGARIAN -> StringsBg
  AppLanguage.CROATIAN -> StringsHr
  AppLanguage.SERBIAN -> StringsSr
  AppLanguage.UZBEK -> StringsUz
  AppLanguage.KAZAKH -> StringsKk
  AppLanguage.GEORGIAN -> StringsKa
  AppLanguage.KYRGYZ -> StringsKy
  AppLanguage.TURKMEN -> StringsTk
  AppLanguage.INDONESIAN -> StringsId
  AppLanguage.MALAY -> StringsMs
  AppLanguage.VIETNAMESE -> StringsVi
  AppLanguage.THAI -> StringsTh
  AppLanguage.HEBREW -> StringsHe
  AppLanguage.URDU -> StringsUr
  AppLanguage.BENGALI -> StringsBn
  AppLanguage.SWAHILI -> StringsSw
  AppLanguage.CHINESE_TRADITIONAL -> StringsZhTw
  AppLanguage.BELARUSIAN -> StringsBe
  AppLanguage.TAJIK -> StringsTg
  AppLanguage.TATAR -> StringsTt
  AppLanguage.ESTONIAN -> StringsEt
  AppLanguage.LATVIAN -> StringsLv
  AppLanguage.LITHUANIAN -> StringsLt
  AppLanguage.SLOVENIAN -> StringsSl
  AppLanguage.BOSNIAN -> StringsBs
  AppLanguage.ALBANIAN -> StringsSq
  AppLanguage.MACEDONIAN -> StringsMk
  AppLanguage.MONGOLIAN -> StringsMn
  AppLanguage.CATALAN -> StringsCa
  AppLanguage.GALICIAN -> StringsGl
  AppLanguage.BASQUE -> StringsEu
  AppLanguage.IRISH -> StringsGa
  AppLanguage.ICELANDIC -> StringsIs
  AppLanguage.KURDISH -> StringsKu
  AppLanguage.PASHTO -> StringsPs
  AppLanguage.TAMIL -> StringsTa
  AppLanguage.TELUGU -> StringsTe
  AppLanguage.MARATHI -> StringsMr
  AppLanguage.GUJARATI -> StringsGu
  AppLanguage.PUNJABI -> StringsPa
  AppLanguage.NEPALI -> StringsNe
  AppLanguage.SINHALA -> StringsSi
  AppLanguage.FILIPINO -> StringsFil
  AppLanguage.KHMER -> StringsKm
  AppLanguage.BURMESE -> StringsMy
  AppLanguage.AMHARIC -> StringsAm
  AppLanguage.HAUSA -> StringsHa
  AppLanguage.YORUBA -> StringsYo
  AppLanguage.AFRIKAANS -> StringsAf
}

val LocalAppStrings = staticCompositionLocalOf<AppStrings> { StringsEn }
