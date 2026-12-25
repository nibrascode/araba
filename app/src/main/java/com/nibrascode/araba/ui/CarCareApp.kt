package com.nibrascode.araba.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Garage
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Garage
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.i18n.stringsForLanguage
import com.nibrascode.araba.core.model.UserPreferences
import com.nibrascode.araba.navigation.AppRoute
import com.nibrascode.araba.ui.ai.AiAssistantScreen
import com.nibrascode.araba.ui.analytics.ExpenseAnalyticsScreen
import com.nibrascode.araba.ui.backup.BackupScreen
import com.nibrascode.araba.ui.carmode.CarModeScreen
import com.nibrascode.araba.ui.compare.VehicleComparisonScreen
import com.nibrascode.araba.ui.dashboard.DashboardScreen
import com.nibrascode.araba.ui.documents.DocumentVaultScreen
import com.nibrascode.araba.ui.ev.EvChargingScreen
import com.nibrascode.araba.ui.fines.FinesAndClaimsScreen
import com.nibrascode.araba.ui.forecast.SeasonalAndForecastScreen
import com.nibrascode.araba.ui.fuel.FuelScreen
import com.nibrascode.araba.ui.garage.GarageScreen
import com.nibrascode.araba.ui.guide.AutoCareGuideScreen
import com.nibrascode.araba.ui.health.HealthCenterScreen
import com.nibrascode.araba.ui.hubs.ServicesHubScreen
import com.nibrascode.araba.ui.hubs.ToolsHubScreen
import com.nibrascode.araba.ui.inspection.InspectionChecklistScreen
import com.nibrascode.araba.ui.maintenance.MaintenanceScreen
import com.nibrascode.araba.ui.obd.ObdLabScreen
import com.nibrascode.araba.ui.onboarding.OnboardingScreen
import android.app.Activity
import com.nibrascode.araba.ui.parking.ParkingScreen
import com.nibrascode.araba.ui.privacy.PrivacyConsentScreen
import com.nibrascode.araba.ui.passport.ResalePassportScreen
import com.nibrascode.araba.ui.reminders.RemindersScreen
import com.nibrascode.araba.ui.repairs.RepairScreen
import com.nibrascode.araba.ui.scanner.SmartScannerScreen
import com.nibrascode.araba.ui.search.GlobalSearchScreen
import com.nibrascode.araba.ui.settings.AboutPrivacyScreen
import com.nibrascode.araba.ui.settings.SettingsScreen
import com.nibrascode.araba.ui.shared.SharedGarageScreen
import com.nibrascode.araba.ui.sos.RoadsideSosScreen
import com.nibrascode.araba.ui.theme.CarCareTheme
import com.nibrascode.araba.ui.tires.TireScreen
import com.nibrascode.araba.ui.trips.TripAndChecklistScreen
import com.nibrascode.araba.ui.vehicle.VehicleProfileScreen
import com.nibrascode.araba.ui.vehicle.VehicleRegistrationScreen
import com.nibrascode.araba.ui.voice.DriveVoiceScreen
import com.nibrascode.araba.ui.widget.WidgetUpdater
import com.nibrascode.araba.ui.workshops.WorkshopsAndWarrantyScreen

private data class TopLevelNavItem(
  val route: AppRoute,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

@Composable
fun CarCareApp(
  launchRoute: String? = null,
  launchRouteTrigger: Long = 0L,
  mainViewModel: MainViewModel = hiltViewModel(),
) {
  val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()

  when (val state = uiState) {
    MainUiState.Loading -> {
      CarCareTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
          Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
          }
        }
      }
    }
    is MainUiState.Ready -> {
      val prefs = state.preferences
      val strings = stringsForLanguage(prefs.language)
      val layoutDirection = if (prefs.language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

      CompositionLocalProvider(
        LocalAppStrings provides strings,
        LocalLayoutDirection provides layoutDirection,
      ) {
        CarCareTheme(
          themeMode = prefs.themeMode,
          language = prefs.language,
        ) {
          val activityContext = LocalContext.current
          if (!prefs.privacyConsentAccepted) {
            PrivacyConsentScreen(
              initialLanguage = prefs.language,
              onAccept = { mainViewModel.acceptPrivacyConsent() },
              onDecline = { (activityContext as? Activity)?.finishAffinity() },
            )
          } else {
            CarCareNavigationShell(
              preferences = prefs,
              hasAnyVehicle = state.hasAnyVehicle,
              mainViewModel = mainViewModel,
              launchRoute = launchRoute,
              launchRouteTrigger = launchRouteTrigger,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CarCareNavigationShell(
  preferences: UserPreferences,
  hasAnyVehicle: Boolean,
  mainViewModel: MainViewModel,
  launchRoute: String? = null,
  launchRouteTrigger: Long = 0L,
) {
  val navController = rememberNavController()
  val strings = LocalAppStrings.current
  val context = LocalContext.current
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  var handledTrigger by rememberSaveable { mutableStateOf(-1L) }

  LaunchedEffect(preferences) {
    WidgetUpdater.refreshAll(context)
  }

  LaunchedEffect(launchRoute, launchRouteTrigger, preferences.onboardingCompleted) {
    if (preferences.onboardingCompleted && launchRoute != null && handledTrigger != launchRouteTrigger) {
      handledTrigger = launchRouteTrigger
      when (launchRoute) {
        "fuel" -> navController.navigate(AppRoute.Fuel) { launchSingleTop = true }
        "maintenance" -> navController.navigate(AppRoute.Maintenance) { launchSingleTop = true }
        "sos" -> navController.navigate(AppRoute.RoadsideSos) { launchSingleTop = true }
        "parking", "parking_bt" -> navController.navigate(AppRoute.Parking) { launchSingleTop = true }
        "reminders" -> navController.navigate(AppRoute.Reminders) { launchSingleTop = true }
        "workshops" -> navController.navigate(AppRoute.WorkshopsAndWarranty) { launchSingleTop = true }
        "fines" -> navController.navigate(AppRoute.FinesAndClaims) { launchSingleTop = true }
        "trips", "trips_bt" -> navController.navigate(AppRoute.TripLogbook) { launchSingleTop = true }
        "search" -> navController.navigate(AppRoute.GlobalSearch) { launchSingleTop = true }
        "inspection" -> navController.navigate(AppRoute.InspectionChecklist) { launchSingleTop = true }
        "car_mode" -> navController.navigate(AppRoute.CarMode) { launchSingleTop = true }
        "analytics" -> {
          navController.navigate(AppRoute.ExpenseAnalytics) {
            popUpTo(navController.graph.findStartDestination().id) {
              saveState = true
            }
            launchSingleTop = true
            restoreState = true
          }
        }
      }
    }
  }

  val startDestination: AppRoute = if (preferences.onboardingCompleted) {
    AppRoute.Dashboard
  } else {
    AppRoute.Onboarding
  }

  val topLevelItems = listOf(
    TopLevelNavItem(
      route = AppRoute.Dashboard,
      label = strings.navDashboard,
      selectedIcon = Icons.Filled.Dashboard,
      unselectedIcon = Icons.Outlined.Dashboard,
      testTag = "nav_dashboard",
    ),
    TopLevelNavItem(
      route = AppRoute.Garage,
      label = strings.navGarage,
      selectedIcon = Icons.Filled.Garage,
      unselectedIcon = Icons.Outlined.Garage,
      testTag = "nav_garage",
    ),
    TopLevelNavItem(
      route = AppRoute.ServicesHub,
      label = strings.navServices,
      selectedIcon = Icons.Filled.Build,
      unselectedIcon = Icons.Outlined.Build,
      testTag = "nav_services",
    ),
    TopLevelNavItem(
      route = AppRoute.ExpenseAnalytics,
      label = strings.navAnalytics,
      selectedIcon = Icons.Filled.AttachMoney,
      unselectedIcon = Icons.Outlined.AttachMoney,
      testTag = "nav_analytics",
    ),
    TopLevelNavItem(
      route = AppRoute.ToolsHub,
      label = strings.navTools,
      selectedIcon = Icons.Filled.Tune,
      unselectedIcon = Icons.Outlined.Tune,
      testTag = "nav_tools",
    ),
  )

  val showTopLevelBar = currentDestination?.let { dest ->
    dest.hasRoute<AppRoute.Dashboard>() ||
      dest.hasRoute<AppRoute.Garage>() ||
      dest.hasRoute<AppRoute.ServicesHub>() ||
      dest.hasRoute<AppRoute.ExpenseAnalytics>() ||
      dest.hasRoute<AppRoute.ToolsHub>()
  } ?: false

  fun navigateTopLevel(route: AppRoute) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) {
        saveState = true
      }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      bottomBar = {
        if (showTopLevelBar && !useNavigationRail) {
          NavigationBar(
            windowInsets = WindowInsets.navigationBars,
            containerColor = MaterialTheme.colorScheme.surface,
          ) {
            topLevelItems.forEach { item ->
              val selected = currentDestination.hasRoute(item.route::class)
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = item.label,
                  )
                },
                label = { Text(item.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (showTopLevelBar && useNavigationRail) {
          NavigationRail(
            containerColor = MaterialTheme.colorScheme.surface,
          ) {
            topLevelItems.forEach { item ->
              val selected = currentDestination.hasRoute(item.route::class)
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = item.label,
                  )
                },
                label = { Text(item.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = startDestination,
          modifier = Modifier.weight(1f),
        ) {
          composable<AppRoute.Onboarding> {
            OnboardingScreen(
              preferences = preferences,
              onSelectLanguage = mainViewModel::setLanguage,
              onSelectCountry = mainViewModel::setCountryRegion,
              onSelectDistanceUnit = mainViewModel::setDistanceUnit,
              onSelectNumeralStyle = mainViewModel::setNumeralStyle,
              onSelectCurrency = mainViewModel::setDefaultCurrency,
              onCompleteOnboarding = {
                mainViewModel.completeOnboarding()
                navController.navigate(AppRoute.Dashboard) {
                  popUpTo<AppRoute.Onboarding> { inclusive = true }
                  launchSingleTop = true
                }
                if (!hasAnyVehicle) {
                  navController.navigate(AppRoute.VehicleRegistration(vehicleId = null)) {
                    launchSingleTop = true
                  }
                }
              },
            )
          }

          composable<AppRoute.Dashboard> {
            DashboardScreen(
              preferences = preferences,
              onNavigateToGarage = { navigateTopLevel(AppRoute.Garage) },
              onNavigateToAddVehicle = {
                navController.navigate(AppRoute.VehicleRegistration(vehicleId = null))
              },
              onNavigateToVehicleProfile = { id ->
                navController.navigate(AppRoute.VehicleProfile(vehicleId = id))
              },
              onOpenSettings = { navController.navigate(AppRoute.Settings) },
              onOpenSearch = { navController.navigate(AppRoute.GlobalSearch) },
              onOpenFuel = { navController.navigate(AppRoute.Fuel) },
              onOpenMaintenance = { navController.navigate(AppRoute.Maintenance) },
              onOpenRepairs = { navController.navigate(AppRoute.Repairs) },
              onOpenTires = { navController.navigate(AppRoute.Tires) },
              onOpenDocuments = { navController.navigate(AppRoute.Documents) },
              onOpenReminders = { navController.navigate(AppRoute.Reminders) },
              onOpenHealth = { navController.navigate(AppRoute.HealthCenter) },
              onOpenAiAssistant = { navController.navigate(AppRoute.AiAssistant) },
              onOpenObdLab = { navController.navigate(AppRoute.ObdLab) },
              onOpenRoadsideSos = { navController.navigate(AppRoute.RoadsideSos) },
              onOpenTrips = { navController.navigate(AppRoute.TripLogbook) },
              onOpenScanner = { navController.navigate(AppRoute.SmartScanner()) },
              onOpenPassport = { id -> navController.navigate(AppRoute.ResalePassport(vehicleId = id)) },
              onOpenParking = { navController.navigate(AppRoute.Parking) },
              onOpenEvCharging = { navController.navigate(AppRoute.EvCharging) },
              onOpenForecast = { navController.navigate(AppRoute.SeasonalForecast) },
              onOpenAnalytics = { navigateTopLevel(AppRoute.ExpenseAnalytics) },
              onOpenWorkshops = { navController.navigate(AppRoute.WorkshopsAndWarranty) },
              onOpenFines = { navController.navigate(AppRoute.FinesAndClaims) },
              onOpenSharedGarage = { navController.navigate(AppRoute.SharedGarage) },
              onOpenInspection = { navController.navigate(AppRoute.InspectionChecklist) },
              onOpenAutoCareGuide = { tab -> navController.navigate(AppRoute.AutoCareGuide(initialTab = tab)) },
              onOpenDriveVoiceLab = { navController.navigate(AppRoute.DriveVoiceLab) },
              onOpenCarMode = { navController.navigate(AppRoute.CarMode) },
              onUpdateQuickActions = mainViewModel::setDashboardQuickActions,
            )
          }

          composable<AppRoute.Garage> {
            GarageScreen(
              preferences = preferences,
              onAddVehicle = {
                navController.navigate(AppRoute.VehicleRegistration(vehicleId = null))
              },
              onEditVehicle = { id ->
                navController.navigate(AppRoute.VehicleRegistration(vehicleId = id))
              },
              onOpenVehicleProfile = { id ->
                navController.navigate(AppRoute.VehicleProfile(vehicleId = id))
              },
              onOpenComparison = { navController.navigate(AppRoute.VehicleComparison) },
            )
          }

          composable<AppRoute.ServicesHub> {
            ServicesHubScreen(
              onOpenMaintenance = { navController.navigate(AppRoute.Maintenance) },
              onOpenFuel = { navController.navigate(AppRoute.Fuel) },
              onOpenRepairs = { navController.navigate(AppRoute.Repairs) },
              onOpenTires = { navController.navigate(AppRoute.Tires) },
              onOpenDocuments = { navController.navigate(AppRoute.Documents) },
              onOpenReminders = { navController.navigate(AppRoute.Reminders) },
              onOpenTrips = { navController.navigate(AppRoute.TripLogbook) },
              onOpenEvCharging = { navController.navigate(AppRoute.EvCharging) },
              onOpenParking = { navController.navigate(AppRoute.Parking) },
              onOpenWorkshops = { navController.navigate(AppRoute.WorkshopsAndWarranty) },
              onOpenFines = { navController.navigate(AppRoute.FinesAndClaims) },
              onOpenAutoCareGuide = { tab -> navController.navigate(AppRoute.AutoCareGuide(initialTab = tab)) },
            )
          }

          composable<AppRoute.ExpenseAnalytics> {
            ExpenseAnalyticsScreen(
              preferences = preferences,
              onOpenComparison = { navController.navigate(AppRoute.VehicleComparison) },
            )
          }

          composable<AppRoute.ToolsHub> {
            ToolsHubScreen(
              onOpenHealth = { navController.navigate(AppRoute.HealthCenter) },
              onOpenAiAssistant = { navController.navigate(AppRoute.AiAssistant) },
              onOpenObdLab = { navController.navigate(AppRoute.ObdLab) },
              onOpenBackup = { navController.navigate(AppRoute.Backup) },
              onOpenSettings = { navController.navigate(AppRoute.Settings) },
              onOpenAboutPrivacy = { navController.navigate(AppRoute.AboutPrivacy) },
              onOpenRoadsideSos = { navController.navigate(AppRoute.RoadsideSos) },
              onOpenSmartScanner = { navController.navigate(AppRoute.SmartScanner()) },
              onOpenResalePassport = { navController.navigate(AppRoute.ResalePassport()) },
              onOpenSeasonalForecast = { navController.navigate(AppRoute.SeasonalForecast) },
              onOpenComparison = { navController.navigate(AppRoute.VehicleComparison) },
              onOpenSharedGarage = { navController.navigate(AppRoute.SharedGarage) },
              onOpenSearch = { navController.navigate(AppRoute.GlobalSearch) },
              onOpenInspection = { navController.navigate(AppRoute.InspectionChecklist) },
              onOpenAutoCareGuide = { tab -> navController.navigate(AppRoute.AutoCareGuide(initialTab = tab)) },
              onOpenDriveVoiceLab = { navController.navigate(AppRoute.DriveVoiceLab) },
              onOpenCarMode = { navController.navigate(AppRoute.CarMode) },
            )
          }

          composable<AppRoute.VehicleRegistration> {
            VehicleRegistrationScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
              onSaved = { savedId ->
                navController.popBackStack()
                navController.navigate(AppRoute.VehicleProfile(vehicleId = savedId)) {
                  launchSingleTop = true
                }
              },
            )
          }

          composable<AppRoute.VehicleProfile> {
            VehicleProfileScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
              onEditVehicle = { id ->
                navController.navigate(AppRoute.VehicleRegistration(vehicleId = id))
              },
              onOpenResalePassport = { id ->
                navController.navigate(AppRoute.ResalePassport(vehicleId = id))
              },
              onOpenParking = { navController.navigate(AppRoute.Parking) },
              onOpenEvCharging = { navController.navigate(AppRoute.EvCharging) },
              onOpenForecast = { navController.navigate(AppRoute.SeasonalForecast) },
              onOpenAutoCareGuide = { tab -> navController.navigate(AppRoute.AutoCareGuide(initialTab = tab)) },
            )
          }

          composable<AppRoute.Maintenance> {
            MaintenanceScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Fuel> {
            FuelScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Repairs> {
            RepairScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Tires> {
            TireScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Documents> {
            DocumentVaultScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Reminders> {
            RemindersScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.HealthCenter> {
            HealthCenterScreen(
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.AiAssistant> {
            AiAssistantScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.ObdLab> {
            ObdLabScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Backup> {
            BackupScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.RoadsideSos> {
            RoadsideSosScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
              onOpenCameraLightScanner = {
                navController.navigate(AppRoute.SmartScanner(initialMode = "dash_light"))
              },
            )
          }

          composable<AppRoute.ResalePassport> {
            ResalePassportScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.TripLogbook> {
            TripAndChecklistScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.SmartScanner> { backStackEntry ->
            val route = backStackEntry.toRoute<AppRoute.SmartScanner>()
            SmartScannerScreen(
              preferences = preferences,
              initialMode = route.initialMode,
              onNavigateBack = { navController.popBackStack() },
              onOpenFuel = { navController.navigate(AppRoute.Fuel) },
              onOpenRegistration = { id ->
                navController.navigate(AppRoute.VehicleRegistration(vehicleId = id))
              },
            )
          }

          composable<AppRoute.Parking> {
            ParkingScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.EvCharging> {
            EvChargingScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.SeasonalForecast> {
            SeasonalAndForecastScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.Settings> {
            SettingsScreen(
              preferences = preferences,
              onSelectTheme = mainViewModel::setThemeMode,
              onSelectCountry = mainViewModel::setCountryRegion,
              onSelectLanguage = mainViewModel::setLanguage,
              onSelectDistanceUnit = mainViewModel::setDistanceUnit,
              onSelectNumeralStyle = mainViewModel::setNumeralStyle,
              onSelectCurrency = mainViewModel::setDefaultCurrency,
              onOpenAboutPrivacy = { navController.navigate(AppRoute.AboutPrivacy) },
              onOpenOnboarding = { navController.navigate(AppRoute.Onboarding) },
              onToggleVaultLock = mainViewModel::setVaultLockEnabled,
              onToggleNotifications = mainViewModel::setNotificationsEnabled,
              onOpenBackup = { navController.navigate(AppRoute.Backup) },
              onToggleBtTrigger = mainViewModel::setBluetoothTriggerEnabled,
              onSelectBtDevice = mainViewModel::setBluetoothCarDevice,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.AboutPrivacy> {
            AboutPrivacyScreen(
              preferences = preferences,
              onToggleAnalyticsConsent = mainViewModel::setAnalyticsConsent,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.VehicleComparison> {
            VehicleComparisonScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.WorkshopsAndWarranty> {
            WorkshopsAndWarrantyScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.FinesAndClaims> {
            FinesAndClaimsScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.SharedGarage> {
            SharedGarageScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.GlobalSearch> {
            GlobalSearchScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
              onNavigateToRoute = { routeKey ->
                when (routeKey) {
                  "maintenance" -> navController.navigate(AppRoute.Maintenance)
                  "fuel" -> navController.navigate(AppRoute.Fuel)
                  "repairs" -> navController.navigate(AppRoute.Repairs)
                  "tires" -> navController.navigate(AppRoute.Tires)
                  "analytics" -> navigateTopLevel(AppRoute.ExpenseAnalytics)
                  "fines" -> navController.navigate(AppRoute.FinesAndClaims)
                  "workshops" -> navController.navigate(AppRoute.WorkshopsAndWarranty)
                  "documents" -> navController.navigate(AppRoute.Documents)
                  "trips" -> navController.navigate(AppRoute.TripLogbook)
                  "ev" -> navController.navigate(AppRoute.EvCharging)
                  "inspection" -> navController.navigate(AppRoute.InspectionChecklist)
                }
              },
            )
          }

          composable<AppRoute.InspectionChecklist> {
            InspectionChecklistScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.AutoCareGuide> { backStackEntry ->
            val route = backStackEntry.toRoute<AppRoute.AutoCareGuide>()
            AutoCareGuideScreen(
              preferences = preferences,
              initialTab = route.initialTab,
              onNavigateBack = { navController.popBackStack() },
              onOpenCameraLightScanner = {
                navController.navigate(AppRoute.SmartScanner(initialMode = "dash_light"))
              },
              onOpenDamageScanner = {
                navController.navigate(AppRoute.SmartScanner(initialMode = "damage"))
              },
            )
          }

          composable<AppRoute.DriveVoiceLab> {
            DriveVoiceScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
            )
          }

          composable<AppRoute.CarMode> {
            CarModeScreen(
              preferences = preferences,
              onNavigateBack = { navController.popBackStack() },
              onOpenDriveVoiceLab = { navController.navigate(AppRoute.DriveVoiceLab) },
              onOpenObdLab = { navController.navigate(AppRoute.ObdLab) },
              onOpenRoadsideSos = { navController.navigate(AppRoute.RoadsideSos) },
            )
          }
        }
      }
    }
  }
}
