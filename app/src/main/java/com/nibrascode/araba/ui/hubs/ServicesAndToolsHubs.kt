package com.nibrascode.araba.ui.hubs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CarRepair
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Emergency
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.FolderShared
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TireRepair
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CarCareTopBar
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.ui.widget.WidgetUpdater
import kotlinx.coroutines.launch

@Composable
fun ServicesHubScreen(
  onOpenMaintenance: () -> Unit,
  onOpenFuel: () -> Unit,
  onOpenRepairs: () -> Unit,
  onOpenTires: () -> Unit,
  onOpenDocuments: () -> Unit,
  onOpenReminders: () -> Unit,
  onOpenTrips: () -> Unit = {},
  onOpenEvCharging: () -> Unit = {},
  onOpenParking: () -> Unit = {},
  onOpenWorkshops: () -> Unit = {},
  onOpenFines: () -> Unit = {},
  onOpenAutoCareGuide: (Int) -> Unit = {},
) {
  val strings = LocalAppStrings.current
  Scaffold(
    topBar = { CarCareTopBar(title = strings.navServices) },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier
          .widthIn(max = 720.dp)
          .fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        item {
          HubNavigationCard(
            title = strings.guideTitle,
            subtitle = strings.guideSubtitle,
            icon = Icons.Default.MenuBook,
            testTag = "hub_services_guide_card",
            onClick = { onOpenAutoCareGuide(1) },
          )
        }
        item {
          HubNavigationCard(
            title = strings.maintTitle,
            subtitle = strings.maintRecommendationSourceNote,
            icon = Icons.Default.Build,
            testTag = "hub_maintenance_card",
            onClick = onOpenMaintenance,
          )
        }
        item {
          HubNavigationCard(
            title = strings.fuelTitle,
            subtitle = strings.fuelTrendTitle,
            icon = Icons.Default.LocalGasStation,
            testTag = "hub_fuel_card",
            onClick = onOpenFuel,
          )
        }
        item {
          HubNavigationCard(
            title = strings.repairTitle,
            subtitle = "${strings.repairTabJournal} • ${strings.repairTabTimeline}",
            icon = Icons.Default.CarRepair,
            testTag = "hub_repairs_card",
            onClick = onOpenRepairs,
          )
        }
        item {
          HubNavigationCard(
            title = strings.tireTitle,
            subtitle = "${strings.tireTreadMmLabel} • ${strings.tirePressurePsiLabel}",
            icon = Icons.Default.TireRepair,
            testTag = "hub_tires_card",
            onClick = onOpenTires,
          )
        }
        item {
          HubNavigationCard(
            title = strings.docVaultTitle,
            subtitle = strings.docEncryptedBadge,
            icon = Icons.Default.FolderShared,
            testTag = "hub_documents_card",
            onClick = onOpenDocuments,
          )
        }
        item {
          HubNavigationCard(
            title = strings.reminderTitle,
            subtitle = strings.reminderDueDateLabel,
            icon = Icons.Default.Notifications,
            testTag = "hub_reminders_card",
            onClick = onOpenReminders,
          )
        }
        item {
          HubNavigationCard(
            title = strings.tripTitle,
            subtitle = strings.tripSubtitle,
            icon = Icons.Default.Route,
            testTag = "hub_trips_card",
            onClick = onOpenTrips,
          )
        }
        item {
          HubNavigationCard(
            title = strings.evTitle,
            subtitle = strings.evSubtitle,
            icon = Icons.Default.ElectricBolt,
            testTag = "hub_ev_card",
            onClick = onOpenEvCharging,
          )
        }
        item {
          HubNavigationCard(
            title = strings.parkingTitle,
            subtitle = strings.parkingSubtitle,
            icon = Icons.Default.LocalParking,
            testTag = "hub_parking_card",
            onClick = onOpenParking,
          )
        }
        item {
          HubNavigationCard(
            title = strings.workshopTitle,
            subtitle = strings.workshopSubtitle,
            icon = Icons.Default.VerifiedUser,
            testTag = "hub_workshops_card",
            onClick = onOpenWorkshops,
          )
        }
        item {
          HubNavigationCard(
            title = strings.finesTitle,
            subtitle = strings.finesSubtitle,
            icon = Icons.Default.Gavel,
            testTag = "hub_fines_card",
            onClick = onOpenFines,
          )
        }
      }
    }
  }
}

@Composable
fun ToolsHubScreen(
  onOpenHealth: () -> Unit,
  onOpenAiAssistant: () -> Unit,
  onOpenObdLab: () -> Unit,
  onOpenBackup: () -> Unit,
  onOpenSettings: () -> Unit,
  onOpenAboutPrivacy: () -> Unit,
  onOpenRoadsideSos: () -> Unit = {},
  onOpenSmartScanner: () -> Unit = {},
  onOpenResalePassport: () -> Unit = {},
  onOpenSeasonalForecast: () -> Unit = {},
  onOpenComparison: () -> Unit = {},
  onOpenSharedGarage: () -> Unit = {},
  onOpenSearch: () -> Unit = {},
  onOpenInspection: () -> Unit = {},
  onOpenAutoCareGuide: (Int) -> Unit = {},
  onOpenDriveVoiceLab: () -> Unit = {},
  onOpenCarMode: () -> Unit = {},
) {
  val strings = LocalAppStrings.current
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  Scaffold(
    topBar = { CarCareTopBar(title = strings.navTools) },
    snackbarHost = { SnackbarHost(snackbarHostState) },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier
          .widthIn(max = 720.dp)
          .fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        item {
          HubNavigationCard(
            title = if (strings.navTools == "Alətlər") "Etibarlılıq Atlası (1996–2026)" else "Reliability Atlas (1996–2026)",
            subtitle = if (strings.navTools == "Alətlər") "108 marka/nəsil: alınacaq və qaçınılmalı illər, riskli aqreqatlar" else "108 vehicle generations: best/avoid years, risky units & buying checks",
            icon = Icons.Default.MenuBook,
            testTag = "hub_tools_reliability_atlas_card",
            onClick = { onOpenAutoCareGuide(6) },
          )
        }
        item {
          HubNavigationCard(
            title = strings.carModeTitle,
            subtitle = strings.carModeSubtitle,
            icon = Icons.Default.Speed,
            testTag = "hub_car_mode_card",
            onClick = onOpenCarMode,
          )
        }
        item {
          HubNavigationCard(
            title = strings.searchTitle,
            subtitle = strings.searchPlaceholder,
            icon = Icons.Default.Search,
            testTag = "hub_search_card",
            onClick = onOpenSearch,
          )
        }
        item {
          HubNavigationCard(
            title = strings.guideTitle,
            subtitle = strings.guideSubtitle,
            icon = Icons.Default.MenuBook,
            testTag = "hub_tools_guide_card",
            onClick = { onOpenAutoCareGuide(2) },
          )
        }
        item {
          HubNavigationCard(
            title = strings.inspectionTitle,
            subtitle = strings.inspectionVerdictReady,
            icon = Icons.Default.FactCheck,
            testTag = "hub_inspection_card",
            onClick = onOpenInspection,
          )
        }
        item {
          HubNavigationCard(
            title = strings.sosTitle,
            subtitle = strings.sosSubtitle,
            icon = Icons.Default.Emergency,
            testTag = "hub_sos_card",
            onClick = onOpenRoadsideSos,
          )
        }
        item {
          HubNavigationCard(
            title = strings.scannerTitle,
            subtitle = strings.scannerSubtitle,
            icon = Icons.Default.DocumentScanner,
            testTag = "hub_scanner_card",
            onClick = onOpenSmartScanner,
          )
        }
        item {
          HubNavigationCard(
            title = strings.passportTitle,
            subtitle = strings.passportSubtitle,
            icon = Icons.Default.PictureAsPdf,
            testTag = "hub_passport_card",
            onClick = onOpenResalePassport,
          )
        }
        item {
          HubNavigationCard(
            title = strings.forecastTitle,
            subtitle = strings.forecastSubtitle,
            icon = Icons.Default.AutoGraph,
            testTag = "hub_forecast_card",
            onClick = onOpenSeasonalForecast,
          )
        }
        item {
          HubNavigationCard(
            title = strings.compareTitle,
            subtitle = strings.compareSubtitle,
            icon = Icons.Default.CompareArrows,
            testTag = "hub_compare_card",
            onClick = onOpenComparison,
          )
        }
        item {
          HubNavigationCard(
            title = strings.sharedGarageTitle,
            subtitle = strings.sharedGarageSubtitle,
            icon = Icons.Default.Group,
            testTag = "hub_shared_garage_card",
            onClick = onOpenSharedGarage,
          )
        }
        item {
          HubNavigationCard(
            title = strings.healthTitle,
            subtitle = strings.healthDisclaimerTitle,
            icon = Icons.Default.HealthAndSafety,
            testTag = "hub_health_card",
            onClick = onOpenHealth,
          )
        }
        item {
          HubNavigationCard(
            title = strings.voiceLabTitle,
            subtitle = strings.voiceLabSubtitle,
            icon = Icons.Default.GraphicEq,
            testTag = "hub_drive_voice_card",
            onClick = onOpenDriveVoiceLab,
          )
        }
        item {
          HubNavigationCard(
            title = strings.aiTitle,
            subtitle = strings.aiSubtitle,
            icon = Icons.Default.AutoAwesome,
            testTag = "hub_ai_card",
            onClick = onOpenAiAssistant,
          )
        }
        item {
          HubNavigationCard(
            title = strings.obdTitle,
            subtitle = strings.obdSubtitle,
            icon = Icons.Default.Bluetooth,
            testTag = "hub_obd_card",
            onClick = onOpenObdLab,
          )
        }
        item {
          HubNavigationCard(
            title = strings.widgetTitle,
            subtitle = strings.widgetPinBtn,
            icon = Icons.Default.Widgets,
            testTag = "hub_widget_card",
            onClick = {
              val requested = WidgetUpdater.requestPin(context)
              scope.launch {
                snackbarHostState.showSnackbar(
                  if (requested) strings.widgetPinSuccess else strings.widgetPinUnsupported,
                )
              }
            },
          )
        }
        item {
          HubNavigationCard(
            title = strings.backupTitle,
            subtitle = strings.releaseChecklistTitle,
            icon = Icons.Default.Backup,
            testTag = "hub_backup_card",
            onClick = onOpenBackup,
          )
        }
        item {
          HubNavigationCard(
            title = strings.settingsTitle,
            subtitle = "${strings.settingsAppearanceSection} • ${strings.settingsRegionSection}",
            icon = Icons.Default.Settings,
            testTag = "hub_settings_card",
            onClick = onOpenSettings,
          )
        }
        item {
          HubNavigationCard(
            title = strings.aboutTitle,
            subtitle = strings.aboutPrivacyTitle,
            icon = Icons.Default.PrivacyTip,
            testTag = "hub_about_card",
            onClick = onOpenAboutPrivacy,
          )
        }
      }
    }
  }
}

@Composable
private fun HubNavigationCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  testTag: String,
  onClick: () -> Unit,
) {
  CarCareSurfaceCard(
    onClick = onClick,
    modifier = Modifier.testTag(testTag),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier
            .padding(10.dp)
            .size(22.dp),
        )
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.SemiBold,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
        )
      }
      Spacer(modifier = Modifier.size(4.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
