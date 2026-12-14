package com.nibrascode.araba.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Garage
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.PlateBadge
import com.nibrascode.araba.core.designsystem.SectionHeader
import com.nibrascode.araba.core.designsystem.StatusPill
import com.nibrascode.araba.core.designsystem.TelemetryMetricTile
import com.nibrascode.araba.core.designsystem.VehicleHeroPhoto
import com.nibrascode.araba.core.i18n.FormattingUtils
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.DrivingPacePrediction
import com.nibrascode.araba.core.model.HealthState
import com.nibrascode.araba.core.model.UserPreferences
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.VehicleTechnicalSpecs
import com.nibrascode.araba.data.catalog.VehicleCatalog
import com.nibrascode.araba.ui.theme.MonoFontFamily
import com.nibrascode.araba.ui.theme.semanticColors

@Composable
internal fun VehicleSwitcherBar(
  vehicles: List<Vehicle>,
  selectedId: Long,
  onSelect: (Long) -> Unit,
) {
  LazyRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    items(vehicles, key = { it.id }) { vehicle ->
      FilterChip(
        selected = vehicle.id == selectedId,
        onClick = { onSelect(vehicle.id) },
        label = { Text("${vehicle.displayTitle} (${vehicle.registrationPlate})") },
        modifier = Modifier.minimumInteractiveComponentSize(),
      )
    }
  }
}

@Composable
internal fun DashboardBudgetAlertBanner(
  alertCount: Int,
  hasExceededBudget: Boolean,
  preferences: UserPreferences,
  onOpenAnalytics: () -> Unit,
) {
  val strings = LocalAppStrings.current
  val containerColor = if (hasExceededBudget) {
    MaterialTheme.semanticColors.overdueContainer
  } else {
    MaterialTheme.semanticColors.attentionContainer
  }
  val contentColor = if (hasExceededBudget) {
    MaterialTheme.semanticColors.onOverdueContainer
  } else {
    MaterialTheme.semanticColors.onAttentionContainer
  }
  val countStr = FormattingUtils.formatInt(alertCount, preferences.numeralStyle)
  CarCareSurfaceCard(
    onClick = onOpenAnalytics,
    modifier = Modifier.testTag("dashboard_budget_alert_card"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      StatusPill(
        text = if (hasExceededBudget) strings.budgetStatusExceeded else strings.budgetStatusApproaching,
        containerColor = containerColor,
        contentColor = contentColor,
        icon = Icons.Default.Warning,
      )
      Text(
        text = strings.budgetDashboardAlertBanner.replace("{n}", countStr),
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.weight(1f),
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ActiveVehicleHeroCard(
  vehicle: Vehicle,
  techSpecs: VehicleTechnicalSpecs?,
  preferences: UserPreferences,
  totalDrivenTripsKm: Int,
  onUpdateOdometer: () -> Unit,
  onOpenProfile: () -> Unit,
) {
  val strings = LocalAppStrings.current
  val formattedOdometer = FormattingUtils.formatDistance(
    km = vehicle.currentOdometerKm,
    distanceUnit = preferences.distanceUnit,
    kmLabel = strings.unitKm,
    milesLabel = strings.unitMi,
    numeralStyle = preferences.numeralStyle,
  )
  val drivenStr = FormattingUtils.formatDistance(
    km = totalDrivenTripsKm,
    distanceUnit = preferences.distanceUnit,
    kmLabel = strings.unitKm,
    milesLabel = strings.unitMi,
    numeralStyle = preferences.numeralStyle,
  )
  val formattedYear = FormattingUtils.formatInt(
    value = vehicle.modelYear,
    numeralStyle = preferences.numeralStyle,
    withGrouping = false,
  )
  val updatedDate = FormattingUtils.formatDate(
    epochMillis = vehicle.odometerUpdatedAt,
    language = preferences.language,
    numeralStyle = preferences.numeralStyle,
  )
  val catalogSpecs = remember(vehicle.manufacturer, vehicle.model, vehicle.modelYear, vehicle.fuelType, vehicle.transmission) {
    VehicleCatalog.resolveModelSpecs(
      make = vehicle.manufacturer,
      model = vehicle.model,
      modelYear = vehicle.modelYear,
      fuelOverride = vehicle.fuelType,
      transmissionOverride = vehicle.transmission,
    )
  }

  CarCareSurfaceCard(onClick = onOpenProfile) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(164.dp),
    ) {
      VehicleHeroPhoto(
        imagePath = vehicle.imagePath,
        contentDescription = vehicle.displayTitle,
        modifier = Modifier.fillMaxSize(),
      )
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (vehicle.isPrimary) {
          StatusPill(
            text = strings.dashboardPrimaryBadge,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          )
        } else {
          Spacer(modifier = Modifier.size(1.dp))
        }
        PlateBadge(plateText = vehicle.registrationPlate)
      }
      Column(
        modifier = Modifier
          .align(Alignment.BottomStart)
          .padding(12.dp),
      ) {
        Text(
          text = vehicle.displayTitle,
          style = MaterialTheme.typography.headlineSmall,
          color = Color.White,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = buildString {
            append(formattedYear)
            if (vehicle.assemblyCountry.isNotBlank()) {
              append(" • ")
              append(strings.assemblyCountryLabel(vehicle.assemblyCountry))
            }
            if (vehicle.trim.isNotBlank()) {
              append(" • ")
              append(vehicle.trim)
            }
          },
          style = MaterialTheme.typography.bodyMedium,
          color = Color.White.copy(alpha = 0.85f),
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Default.Speed,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = strings.dashboardCurrentOdometer,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = formattedOdometer,
          style = MaterialTheme.typography.headlineMedium.copy(fontFamily = MonoFontFamily),
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "${strings.dashboardOdometerUpdatedOn}: $updatedDate",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = "${strings.dashboardLoggedDrivenLabel}: $drivenStr",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.primary,
          modifier = Modifier.testTag("dashboard_driven_distance_label"),
        )
      }
      OutlinedButton(
        onClick = onUpdateOdometer,
        modifier = Modifier
          .minimumInteractiveComponentSize()
          .testTag("dashboard_update_odometer"),
      ) {
        Icon(
          imageVector = Icons.Default.Edit,
          contentDescription = null,
          modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.dashboardUpdateOdometer)
      }
    }

    Spacer(modifier = Modifier.height(12.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      StatusPill(
        text = strings.fuelLabel(vehicle.fuelType),
        containerColor = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        icon = Icons.Default.LocalGasStation,
      )
      StatusPill(
        text = strings.transmissionLabel(vehicle.transmission),
        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        contentColor = MaterialTheme.colorScheme.onSurface,
      )
      if (vehicle.assemblyCountry.isNotBlank()) {
        StatusPill(
          text = strings.assemblyCountryLabel(vehicle.assemblyCountry),
          containerColor = MaterialTheme.colorScheme.tertiaryContainer,
          contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        )
      }
      val engineBadgeText = buildString {
        val label = strings.engineTypeLabel(vehicle.engineType).ifBlank { catalogSpecs?.engineSummary.orEmpty() }
        append(label)
        val cc = vehicle.engineCapacityCc ?: catalogSpecs?.engineCapacityCc
        if (cc != null && cc > 0 && !label.contains("cc", ignoreCase = true)) {
          if (isNotEmpty()) append(" • ")
          append("${FormattingUtils.formatInt(cc, preferences.numeralStyle)} cc")
        }
      }.trim()
      if (engineBadgeText.isNotEmpty()) {
        StatusPill(
          text = engineBadgeText,
          containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
          contentColor = MaterialTheme.colorScheme.onSurface,
          icon = Icons.Default.Build,
        )
      }
    }

    val oilText = listOfNotNull(
      techSpecs?.oilViscosity?.takeIf { it.isNotBlank() } ?: catalogSpecs?.oilViscosity?.takeIf { it.isNotBlank() },
      techSpecs?.oilCapacityLiters?.takeIf { it.isNotBlank() }?.let { "$it L" }
        ?: catalogSpecs?.oilCapacityLiters?.takeIf { it.isNotBlank() }?.let { "$it L" },
    ).joinToString(" • ")
    val tiresText = listOfNotNull(
      catalogSpecs?.tireSizes?.takeIf { it.isNotBlank() },
      techSpecs?.tirePressureFrontPsi?.takeIf { it.isNotBlank() }?.let { "$it PSI" },
    ).joinToString(" • ")

    if (catalogSpecs != null || oilText.isNotBlank() || tiresText.isNotBlank() || vehicle.vin.isNotBlank()) {
      Spacer(modifier = Modifier.height(12.dp))
      Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("dashboard_vehicle_specs_summary"),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = strings.regModelSpecsTitle,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          if (catalogSpecs != null) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              DashboardSpecLine(
                label = strings.regBodyStyleLabel,
                value = catalogSpecs.bodyStyle,
                modifier = Modifier.weight(1f),
              )
              DashboardSpecLine(
                label = strings.regDrivetrainLabel,
                value = catalogSpecs.drivetrain,
                modifier = Modifier.weight(1f),
              )
            }
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              DashboardSpecLine(
                label = strings.regHorsepowerLabel,
                value = catalogSpecs.horsePowerRange,
                modifier = Modifier.weight(1f),
              )
              if (oilText.isNotBlank()) {
                DashboardSpecLine(
                  label = strings.techSpecOilViscosity,
                  value = oilText,
                  modifier = Modifier.weight(1f),
                )
              }
            }
          } else if (oilText.isNotBlank()) {
            DashboardSpecLine(
              label = strings.techSpecOilViscosity,
              value = oilText,
            )
          }
          if (tiresText.isNotBlank() || vehicle.vin.isNotBlank()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              if (tiresText.isNotBlank()) {
                DashboardSpecLine(
                  label = strings.regTireSizesLabel,
                  value = tiresText,
                  modifier = Modifier.weight(1f),
                )
              }
              if (vehicle.vin.isNotBlank()) {
                DashboardSpecLine(
                  label = strings.regVin,
                  value = vehicle.vin,
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun DashboardSpecLine(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall,
      fontWeight = FontWeight.Medium,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Composable
internal fun GarageOverviewRow(
  activeCount: Int,
  archivedCount: Int,
  preferences: UserPreferences,
  onOpenGarage: () -> Unit,
) {
  val strings = LocalAppStrings.current
  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      SectionHeader(
        title = strings.dashboardGarageSummary,
        icon = Icons.Default.Garage,
        modifier = Modifier.weight(1f),
      )
      TextButton(
        onClick = onOpenGarage,
        modifier = Modifier
          .minimumInteractiveComponentSize()
          .testTag("dashboard_open_garage"),
      ) {
        Text(strings.dashboardOpenGarage)
      }
    }
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      TelemetryMetricTile(
        label = strings.dashboardActiveCountLabel,
        value = FormattingUtils.formatInt(activeCount, preferences.numeralStyle),
        icon = Icons.Default.DirectionsCar,
        modifier = Modifier.weight(1f),
      )
      TelemetryMetricTile(
        label = strings.dashboardArchivedCountLabel,
        value = FormattingUtils.formatInt(archivedCount, preferences.numeralStyle),
        icon = Icons.Default.Garage,
        modifier = Modifier.weight(1f),
        accentColor = MaterialTheme.colorScheme.secondary,
      )
    }
  }
}

@Composable
internal fun DrivingPaceEtaCard(
  prediction: DrivingPacePrediction,
  totalDrivenTripsKm: Int,
  preferences: UserPreferences,
  onOpenMaintenance: () -> Unit,
) {
  val strings = LocalAppStrings.current
  val weeklyStr = FormattingUtils.formatDistance(
    prediction.weeklyKm,
    preferences.distanceUnit,
    strings.unitKm,
    strings.unitMi,
    preferences.numeralStyle,
  )
  val monthlyStr = FormattingUtils.formatDistance(
    prediction.monthlyKm,
    preferences.distanceUnit,
    strings.unitKm,
    strings.unitMi,
    preferences.numeralStyle,
  )
  val itemLabel = prediction.soonestCustomTitle.ifBlank {
    prediction.soonestItemType?.let { strings.maintenanceItemLabel(it) } ?: strings.maintTitle
  }

  CarCareSurfaceCard(
    onClick = onOpenMaintenance,
    modifier = Modifier.testTag("dashboard_pace_card"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.weight(1f),
      ) {
        Icon(
          imageVector = Icons.Default.Timeline,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = strings.paceCardTitle,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
        )
      }
      prediction.estimatedDaysUntilDue?.let { days ->
        val (bg, fg) = when {
          days <= 0 -> MaterialTheme.semanticColors.overdueContainer to MaterialTheme.semanticColors.onOverdueContainer
          days <= 14 -> MaterialTheme.semanticColors.attentionContainer to MaterialTheme.semanticColors.onAttentionContainer
          else -> MaterialTheme.semanticColors.healthyContainer to MaterialTheme.semanticColors.onHealthyContainer
        }
        val pillText = if (days <= 0) {
          strings.reminderDueToday
        } else {
          strings.reminderDaysRemaining.replace("{d}", FormattingUtils.formatInt(days, preferences.numeralStyle))
        }
        StatusPill(text = pillText, containerColor = bg, contentColor = fg)
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    if (prediction.estimatedDaysUntilDue != null && prediction.soonestRemainingKm != null) {
      val remStr = FormattingUtils.formatDistance(
        prediction.soonestRemainingKm.coerceAtLeast(0),
        preferences.distanceUnit,
        strings.unitKm,
        strings.unitMi,
        preferences.numeralStyle,
      )
      Text(
        text = "$itemLabel • $remStr",
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Medium,
      )
      Spacer(modifier = Modifier.height(4.dp))
    }
    val tripsStr = FormattingUtils.formatDistance(
      totalDrivenTripsKm,
      preferences.distanceUnit,
      strings.unitKm,
      strings.unitMi,
      preferences.numeralStyle,
    )
    Text(
      text = "${strings.paceWeeklyLabel}: $weeklyStr  •  ${strings.paceMonthlyLabel}: $monthlyStr  •  ${strings.dashboardLoggedDrivenLabel}: $tripsStr",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
internal fun DashboardHealthStatusSection(
  overallState: HealthState,
  preferences: UserPreferences,
  onOpenHealth: () -> Unit,
) {
  val strings = LocalAppStrings.current
  SectionHeader(
    title = strings.dashboardSystemStatusTitle,
    icon = Icons.Default.VerifiedUser,
  )
  Spacer(modifier = Modifier.height(10.dp))
  val (bg, fg, icon) = when (overallState) {
    HealthState.HEALTHY -> Triple(
      MaterialTheme.semanticColors.healthyContainer,
      MaterialTheme.semanticColors.onHealthyContainer,
      Icons.Default.CheckCircle,
    )
    HealthState.ATTENTION_REQUIRED -> Triple(
      MaterialTheme.semanticColors.attentionContainer,
      MaterialTheme.semanticColors.onAttentionContainer,
      Icons.Default.Warning,
    )
    HealthState.OVERDUE -> Triple(
      MaterialTheme.semanticColors.overdueContainer,
      MaterialTheme.semanticColors.onOverdueContainer,
      Icons.Default.Error,
    )
    HealthState.UNKNOWN -> Triple(
      MaterialTheme.semanticColors.unknownContainer,
      MaterialTheme.colorScheme.onSurfaceVariant,
      Icons.AutoMirrored.Filled.HelpOutline,
    )
  }
  CarCareSurfaceCard(onClick = onOpenHealth) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = strings.dashboardHealthSummaryLabel,
        style = MaterialTheme.typography.titleSmall,
      )
      StatusPill(
        text = strings.healthStateLabel(overallState),
        containerColor = bg,
        contentColor = fg,
        icon = icon,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = if (overallState == HealthState.UNKNOWN) {
        strings.dashboardHealthUnknownExplain
      } else {
        strings.healthDisclaimerBody
      },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(modifier = Modifier.height(12.dp))
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Default.Info,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(16.dp),
      )
      Text(
        text = "${strings.dashboardDocumentsLabel} • ${strings.countryLabel(preferences.countryRegion)}",
        style = MaterialTheme.typography.titleSmall,
      )
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = strings.documentComplianceDescription(preferences.countryRegion),
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
