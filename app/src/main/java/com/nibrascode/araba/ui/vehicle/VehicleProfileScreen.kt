package com.nibrascode.araba.ui.vehicle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EvStation
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Unarchive
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CarCareTopBar
import com.nibrascode.araba.core.designsystem.EmptyStatePanel
import com.nibrascode.araba.core.designsystem.ModelAdvisoryCard
import com.nibrascode.araba.core.designsystem.PlateBadge
import com.nibrascode.araba.core.designsystem.SectionHeader
import com.nibrascode.araba.core.designsystem.StatusPill
import com.nibrascode.araba.core.designsystem.VehicleHeroPhoto
import com.nibrascode.araba.core.i18n.FormattingUtils
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.UserPreferences
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.VehicleModelAdvisory
import com.nibrascode.araba.core.model.VehicleTechnicalSpecs
import com.nibrascode.araba.ui.theme.MonoFontFamily
import com.nibrascode.araba.ui.theme.semanticColors
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VehicleProfileScreen(
  preferences: UserPreferences,
  onNavigateBack: () -> Unit,
  onEditVehicle: (Long) -> Unit,
  onOpenResalePassport: (Long) -> Unit = {},
  onOpenParking: () -> Unit = {},
  onOpenEvCharging: () -> Unit = {},
  onOpenForecast: () -> Unit = {},
  onOpenAutoCareGuide: (Int) -> Unit = {},
  viewModel: VehicleProfileViewModel = hiltViewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val strings = LocalAppStrings.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  val clipboardManager = LocalClipboardManager.current

  var showOdometerDialog by remember { mutableStateOf(false) }
  var showArchiveDialog by remember { mutableStateOf(false) }
  var showDeleteDialog by remember { mutableStateOf(false) }
  var showTechSpecsDialog by remember { mutableStateOf(false) }

  val readyState = uiState as? VehicleProfileUiState.Ready
  val vehicle = readyState?.vehicle
  val techSpecs = readyState?.techSpecs

  if (showTechSpecsDialog && vehicle != null) {
    EditTechSpecsDialog(
      vehicleId = vehicle.id,
      existing = techSpecs,
      onDismiss = { showTechSpecsDialog = false },
      onSave = { updated ->
        viewModel.saveTechSpecs(updated)
        showTechSpecsDialog = false
        scope.launch { snackbarHostState.showSnackbar(strings.techSpecSavedMsg) }
      },
    )
  }

  if (showOdometerDialog && vehicle != null) {
    OdometerUpdateDialog(
      currentOdometerKm = vehicle.currentOdometerKm,
      distanceUnit = preferences.distanceUnit,
      onDismiss = { showOdometerDialog = false },
      onConfirm = { newOdometer ->
        viewModel.updateOdometer(newOdometer)
        showOdometerDialog = false
        scope.launch { snackbarHostState.showSnackbar(strings.msgOdometerUpdated) }
      },
    )
  }

  if (showArchiveDialog && vehicle != null) {
    AlertDialog(
      onDismissRequest = { showArchiveDialog = false },
      title = { Text(strings.garageConfirmArchiveTitle) },
      text = { Text(strings.garageConfirmArchiveMessage) },
      confirmButton = {
        TextButton(
          onClick = {
            viewModel.archive()
            showArchiveDialog = false
          },
        ) {
          Text(strings.confirm)
        }
      },
      dismissButton = {
        TextButton(onClick = { showArchiveDialog = false }) { Text(strings.cancel) }
      },
    )
  }

  if (showDeleteDialog && vehicle != null) {
    AlertDialog(
      onDismissRequest = { showDeleteDialog = false },
      title = { Text(strings.garageConfirmDeleteTitle) },
      text = { Text(strings.garageConfirmDeleteMessage) },
      confirmButton = {
        TextButton(
          onClick = {
            showDeleteDialog = false
            viewModel.delete(onNavigateBack)
          },
        ) {
          Text(strings.confirm, color = MaterialTheme.colorScheme.error)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDeleteDialog = false }) { Text(strings.cancel) }
      },
    )
  }

  Scaffold(
    topBar = {
      CarCareTopBar(
        title = strings.profileTitle,
        onNavigateBack = onNavigateBack,
        actions = {
          if (vehicle != null) {
            IconButton(
              onClick = { onEditVehicle(vehicle.id) },
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("profile_edit_button"),
            ) {
              Icon(imageVector = Icons.Default.Edit, contentDescription = strings.garageEditAction)
            }
          }
        },
      )
    },
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      when (uiState) {
        VehicleProfileUiState.Loading -> {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
          }
        }
        VehicleProfileUiState.NotFound -> {
          Box(modifier = Modifier.padding(16.dp)) {
            EmptyStatePanel(
              icon = Icons.Default.DirectionsCar,
              title = strings.profileNotFound,
              description = "",
              actionLabel = strings.back,
              onAction = onNavigateBack,
            )
          }
        }
        is VehicleProfileUiState.Ready -> {
          val ready = uiState as VehicleProfileUiState.Ready
          val v = ready.vehicle
          ProfileContent(
            vehicle = v,
            techSpecs = ready.techSpecs,
            modelAdvisory = ready.modelAdvisory,
            aiAdvisoryText = ready.aiAdvisoryText,
            isGeneratingAiAdvisory = ready.isGeneratingAiAdvisory,
            aiAdvisoryError = ready.aiAdvisoryError,
            onRequestAiDeepAudit = viewModel::requestAiDeepAdvisory,
            preferences = preferences,
            onUpdateOdometer = { showOdometerDialog = true },
            onEdit = { onEditVehicle(v.id) },
            onEditTechSpecs = { showTechSpecsDialog = true },
            onCopyTechSpecs = { summary ->
              clipboardManager.setText(AnnotatedString(summary))
              scope.launch { snackbarHostState.showSnackbar(strings.techSpecCopiedMsg) }
            },
            onOpenPassport = {
              viewModel.selectAsActive()
              onOpenResalePassport(v.id)
            },
            onOpenParking = {
              viewModel.selectAsActive()
              onOpenParking()
            },
            onOpenEvCharging = {
              viewModel.selectAsActive()
              onOpenEvCharging()
            },
            onOpenForecast = {
              viewModel.selectAsActive()
              onOpenForecast()
            },
            onOpenAutoCareGuide = {
              viewModel.selectAsActive()
              onOpenAutoCareGuide(1)
            },
            onSetPrimary = viewModel::setPrimary,
            onArchive = { showArchiveDialog = true },
            onRestore = viewModel::restore,
            onDelete = { showDeleteDialog = true },
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileContent(
  vehicle: Vehicle,
  techSpecs: VehicleTechnicalSpecs?,
  modelAdvisory: VehicleModelAdvisory?,
  aiAdvisoryText: String?,
  isGeneratingAiAdvisory: Boolean,
  aiAdvisoryError: String?,
  onRequestAiDeepAudit: () -> Unit,
  preferences: UserPreferences,
  onUpdateOdometer: () -> Unit,
  onEdit: () -> Unit,
  onEditTechSpecs: () -> Unit,
  onCopyTechSpecs: (String) -> Unit,
  onOpenPassport: () -> Unit,
  onOpenParking: () -> Unit,
  onOpenEvCharging: () -> Unit,
  onOpenForecast: () -> Unit,
  onOpenAutoCareGuide: () -> Unit,
  onSetPrimary: () -> Unit,
  onArchive: () -> Unit,
  onRestore: () -> Unit,
  onDelete: () -> Unit,
) {
  val strings = LocalAppStrings.current
  val formattedYear = FormattingUtils.formatInt(vehicle.modelYear, preferences.numeralStyle, withGrouping = false)
  val formattedOdometer = FormattingUtils.formatDistance(
    km = vehicle.currentOdometerKm,
    distanceUnit = preferences.distanceUnit,
    kmLabel = strings.unitKm,
    milesLabel = strings.unitMi,
    numeralStyle = preferences.numeralStyle,
  )
  val updatedDate = FormattingUtils.formatDate(vehicle.odometerUpdatedAt, preferences.language, preferences.numeralStyle)

  Column(
    modifier = Modifier
      .widthIn(max = 720.dp)
      .fillMaxSize()
      .verticalScroll(rememberScrollState())
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Hero Header
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(190.dp),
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
      ) {
        StatusPill(
          text = if (vehicle.isArchived) strings.profileStatusArchived else strings.profileStatusActive,
          containerColor = if (vehicle.isArchived) {
            MaterialTheme.semanticColors.attentionContainer
          } else {
            MaterialTheme.semanticColors.healthyContainer
          },
          contentColor = if (vehicle.isArchived) {
            MaterialTheme.semanticColors.onAttentionContainer
          } else {
            MaterialTheme.semanticColors.onHealthyContainer
          },
        )
        PlateBadge(plateText = vehicle.registrationPlate)
      }
      Column(
        modifier = Modifier
          .align(Alignment.BottomStart)
          .padding(14.dp),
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

    // Action Bar
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = onUpdateOdometer,
        modifier = Modifier
          .minimumInteractiveComponentSize()
          .testTag("profile_update_odometer"),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
      ) {
        Icon(Icons.Default.Speed, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.profileOdometerDialogTitle)
      }
      OutlinedButton(
        onClick = onEdit,
        modifier = Modifier.minimumInteractiveComponentSize(),
      ) {
        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.garageEditAction)
      }
      OutlinedButton(
        onClick = onOpenPassport,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("profile_resale_passport_btn"),
      ) {
        Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.passportTitle)
      }
      OutlinedButton(
        onClick = onOpenParking,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("profile_parking_btn"),
      ) {
        Icon(Icons.Default.LocalParking, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.parkingTitle)
      }
      OutlinedButton(
        onClick = onOpenEvCharging,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("profile_ev_btn"),
      ) {
        Icon(Icons.Default.EvStation, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.evTitle)
      }
      OutlinedButton(
        onClick = onOpenForecast,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("profile_forecast_btn"),
      ) {
        Icon(Icons.Default.AutoGraph, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.size(6.dp))
        Text(strings.forecastTitle)
      }
      if (!vehicle.isArchived && !vehicle.isPrimary) {
        OutlinedButton(
          onClick = onSetPrimary,
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.size(6.dp))
          Text(strings.garageSetPrimary)
        }
      }
      if (vehicle.isArchived) {
        OutlinedButton(
          onClick = onRestore,
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Default.Unarchive, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.size(6.dp))
          Text(strings.garageRestoreAction)
        }
      } else {
        OutlinedButton(
          onClick = onArchive,
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Default.Archive, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.size(6.dp))
          Text(strings.garageArchiveAction)
        }
      }
      TextButton(
        onClick = onDelete,
        modifier = Modifier.minimumInteractiveComponentSize(),
      ) {
        Icon(
          Icons.Default.Delete,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.error,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.size(4.dp))
        Text(strings.garageDeleteAction, color = MaterialTheme.colorScheme.error)
      }
    }

    // Technical Specifications
    SectionHeader(title = strings.profileTechnicalSpecs)
    CarCareSurfaceCard {
      SpecRow(strings.regManufacturer.removeSuffix(" *"), vehicle.manufacturer)
      SpecDivider()
      SpecRow(strings.regModel.removeSuffix(" *"), vehicle.model)
      SpecDivider()
      SpecRow(strings.regModelYear.removeSuffix(" *"), formattedYear, mono = true)
      SpecDivider()
      SpecRow(strings.regTrim, vehicle.trim.ifBlank { strings.profileNotSpecified })
      SpecDivider()
      SpecRow(strings.regPlate.removeSuffix(" *"), vehicle.registrationPlate, mono = true)
      SpecDivider()
      SpecRow(strings.regVin, vehicle.vin.ifBlank { strings.profileNotSpecified }, mono = vehicle.vin.isNotBlank())
      SpecDivider()
      SpecRow(strings.regFuelType, strings.fuelLabel(vehicle.fuelType))
      SpecDivider()
      SpecRow(strings.regTransmission, strings.transmissionLabel(vehicle.transmission))
      SpecDivider()
      SpecRow(strings.regEngineType, strings.engineTypeLabel(vehicle.engineType).ifBlank { strings.profileNotSpecified })
      SpecDivider()
      val capText = vehicle.engineCapacityCc?.let {
        "${FormattingUtils.formatInt(it, preferences.numeralStyle)} ${strings.unitCc}"
      } ?: strings.profileNotSpecified
      SpecRow(strings.regEngineCapacity, capText, mono = vehicle.engineCapacityCc != null)
      SpecDivider()
      SpecRow(
        label = strings.regAssemblyCountry,
        value = if (vehicle.assemblyCountry.isBlank()) {
          strings.profileNotSpecified
        } else {
          strings.assemblyCountryLabel(vehicle.assemblyCountry)
        },
      )
      SpecDivider()
      SpecRow(
        label = strings.dashboardCurrentOdometer,
        value = "$formattedOdometer ($updatedDate)",
        mono = true,
      )
    }

    if (modelAdvisory != null) {
      ModelAdvisoryCard(
        advisory = modelAdvisory,
        aiAdvisoryText = aiAdvisoryText,
        isGeneratingAi = isGeneratingAiAdvisory,
        aiError = aiAdvisoryError,
        onRequestAiDeepAudit = onRequestAiDeepAudit,
        onOpenAutoCareGuide = onOpenAutoCareGuide,
        cardTestTag = "profile_model_advisory_card",
        aiButtonTestTag = "profile_ai_advisory_btn",
        initiallyExpanded = true,
      )
    }

    // Quick Reference Technical Spec Card
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      SectionHeader(title = strings.techSpecTitle, modifier = Modifier.weight(1f))
      Row {
        if (techSpecs != null && techSpecs.hasAnySpec) {
          val summaryText = buildList {
            add("${vehicle.displayTitle} (${vehicle.registrationPlate})")
            if (techSpecs.oilViscosity.isNotBlank()) add("${strings.techSpecOilViscosity}: ${techSpecs.oilViscosity}")
            if (techSpecs.oilCapacityLiters.isNotBlank()) add("${strings.techSpecOilCapacity}: ${techSpecs.oilCapacityLiters}")
            if (techSpecs.coolantSpec.isNotBlank()) add("${strings.techSpecCoolant}: ${techSpecs.coolantSpec}")
            if (techSpecs.brakeFluidSpec.isNotBlank()) add("${strings.techSpecBrakeFluid}: ${techSpecs.brakeFluidSpec}")
            if (techSpecs.tirePressureFrontPsi.isNotBlank()) add("${strings.techSpecTirePsiFront}: ${techSpecs.tirePressureFrontPsi}")
            if (techSpecs.tirePressureRearPsi.isNotBlank()) add("${strings.techSpecTirePsiRear}: ${techSpecs.tirePressureRearPsi}")
            if (techSpecs.wheelBoltPattern.isNotBlank()) add("${strings.techSpecBoltPattern}: ${techSpecs.wheelBoltPattern}")
            if (techSpecs.wiperSizes.isNotBlank()) add("${strings.techSpecWipers}: ${techSpecs.wiperSizes}")
            if (techSpecs.headlightBulb.isNotBlank()) add("${strings.techSpecHeadlight}: ${techSpecs.headlightBulb}")
            if (techSpecs.batterySpec.isNotBlank()) add("${strings.techSpecBattery}: ${techSpecs.batterySpec}")
            if (techSpecs.sparkPlugCode.isNotBlank()) add("${strings.techSpecSparkPlug}: ${techSpecs.sparkPlugCode}")
            if (techSpecs.filterCodes.isNotBlank()) add("${strings.techSpecFilters}: ${techSpecs.filterCodes}")
            if (techSpecs.notes.isNotBlank()) add("${strings.commonNotes}: ${techSpecs.notes}")
          }.joinToString("\n")
          IconButton(
            onClick = { onCopyTechSpecs(summaryText) },
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("profile_copy_tech_specs"),
          ) {
            Icon(Icons.Default.ContentCopy, contentDescription = strings.techSpecCopyBtn)
          }
        }
        TextButton(
          onClick = onEditTechSpecs,
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("profile_edit_tech_specs"),
        ) {
          Text(strings.techSpecEditBtn)
        }
      }
    }
    CarCareSurfaceCard(modifier = Modifier.testTag("profile_tech_spec_card")) {
      if (techSpecs == null || !techSpecs.hasAnySpec) {
        Text(
          text = strings.techSpecEmpty,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      } else {
        val rows = listOf(
          strings.techSpecOilViscosity to techSpecs.oilViscosity,
          strings.techSpecOilCapacity to techSpecs.oilCapacityLiters,
          strings.techSpecCoolant to techSpecs.coolantSpec,
          strings.techSpecBrakeFluid to techSpecs.brakeFluidSpec,
          strings.techSpecTirePsiFront to techSpecs.tirePressureFrontPsi,
          strings.techSpecTirePsiRear to techSpecs.tirePressureRearPsi,
          strings.techSpecBoltPattern to techSpecs.wheelBoltPattern,
          strings.techSpecWipers to techSpecs.wiperSizes,
          strings.techSpecHeadlight to techSpecs.headlightBulb,
          strings.techSpecBattery to techSpecs.batterySpec,
          strings.techSpecSparkPlug to techSpecs.sparkPlugCode,
          strings.techSpecFilters to techSpecs.filterCodes,
          strings.commonNotes to techSpecs.notes,
        ).filter { it.second.isNotBlank() }

        rows.forEachIndexed { idx, (lbl, valStr) ->
          if (idx > 0) SpecDivider()
          SpecRow(lbl, valStr, mono = true)
        }
      }
    }

    // Ownership Details
    SectionHeader(title = strings.profileOwnershipRecord)
    CarCareSurfaceCard {
      val purchaseDateText = vehicle.purchaseDateMillis?.let {
        FormattingUtils.formatDate(it, preferences.language, preferences.numeralStyle)
      } ?: strings.profileNotSpecified
      val priceText = vehicle.purchasePrice?.let {
        FormattingUtils.formatCurrency(it, vehicle.currency, preferences.language, preferences.numeralStyle)
      } ?: strings.profileNotSpecified

      SpecRow(strings.regPurchaseDate, purchaseDateText, mono = vehicle.purchaseDateMillis != null)
      SpecDivider()
      SpecRow(strings.regPurchasePrice, priceText, mono = vehicle.purchasePrice != null)
      SpecDivider()
      SpecRow(strings.regNotes, vehicle.notes.ifBlank { strings.profileNotSpecified })
    }
    Spacer(modifier = Modifier.height(16.dp))
  }
}

@Composable
private fun EditTechSpecsDialog(
  vehicleId: Long,
  existing: VehicleTechnicalSpecs?,
  onDismiss: () -> Unit,
  onSave: (VehicleTechnicalSpecs) -> Unit,
) {
  val strings = LocalAppStrings.current
  var oilViscosity by remember(existing) { mutableStateOf(existing?.oilViscosity.orEmpty()) }
  var oilCapacity by remember(existing) { mutableStateOf(existing?.oilCapacityLiters.orEmpty()) }
  var coolant by remember(existing) { mutableStateOf(existing?.coolantSpec.orEmpty()) }
  var brakeFluid by remember(existing) { mutableStateOf(existing?.brakeFluidSpec.orEmpty()) }
  var frontPsi by remember(existing) { mutableStateOf(existing?.tirePressureFrontPsi.orEmpty()) }
  var rearPsi by remember(existing) { mutableStateOf(existing?.tirePressureRearPsi.orEmpty()) }
  var boltPattern by remember(existing) { mutableStateOf(existing?.wheelBoltPattern.orEmpty()) }
  var wipers by remember(existing) { mutableStateOf(existing?.wiperSizes.orEmpty()) }
  var headlight by remember(existing) { mutableStateOf(existing?.headlightBulb.orEmpty()) }
  var battery by remember(existing) { mutableStateOf(existing?.batterySpec.orEmpty()) }
  var sparkPlug by remember(existing) { mutableStateOf(existing?.sparkPlugCode.orEmpty()) }
  var filterCodes by remember(existing) { mutableStateOf(existing?.filterCodes.orEmpty()) }
  var notes by remember(existing) { mutableStateOf(existing?.notes.orEmpty()) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(strings.techSpecTitle) },
    text = {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedTextField(
          value = oilViscosity,
          onValueChange = { oilViscosity = it },
          label = { Text(strings.techSpecOilViscosity) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("spec_oil_viscosity_input"),
        )
        OutlinedTextField(
          value = oilCapacity,
          onValueChange = { oilCapacity = it },
          label = { Text(strings.techSpecOilCapacity) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("spec_oil_capacity_input"),
        )
        OutlinedTextField(
          value = coolant,
          onValueChange = { coolant = it },
          label = { Text(strings.techSpecCoolant) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = brakeFluid,
          onValueChange = { brakeFluid = it },
          label = { Text(strings.techSpecBrakeFluid) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          OutlinedTextField(
            value = frontPsi,
            onValueChange = { frontPsi = it },
            label = { Text(strings.techSpecTirePsiFront) },
            singleLine = true,
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = rearPsi,
            onValueChange = { rearPsi = it },
            label = { Text(strings.techSpecTirePsiRear) },
            singleLine = true,
            modifier = Modifier.weight(1f),
          )
        }
        OutlinedTextField(
          value = boltPattern,
          onValueChange = { boltPattern = it },
          label = { Text(strings.techSpecBoltPattern) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = wipers,
          onValueChange = { wipers = it },
          label = { Text(strings.techSpecWipers) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = headlight,
          onValueChange = { headlight = it },
          label = { Text(strings.techSpecHeadlight) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = battery,
          onValueChange = { battery = it },
          label = { Text(strings.techSpecBattery) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = sparkPlug,
          onValueChange = { sparkPlug = it },
          label = { Text(strings.techSpecSparkPlug) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = filterCodes,
          onValueChange = { filterCodes = it },
          label = { Text(strings.techSpecFilters) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = notes,
          onValueChange = { notes = it },
          label = { Text(strings.commonNotes) },
          maxLines = 2,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          onSave(
            VehicleTechnicalSpecs(
              vehicleId = vehicleId,
              oilViscosity = oilViscosity,
              oilCapacityLiters = oilCapacity,
              coolantSpec = coolant,
              brakeFluidSpec = brakeFluid,
              tirePressureFrontPsi = frontPsi,
              tirePressureRearPsi = rearPsi,
              wheelBoltPattern = boltPattern,
              wiperSizes = wipers,
              headlightBulb = headlight,
              batterySpec = battery,
              sparkPlugCode = sparkPlug,
              filterCodes = filterCodes,
              notes = notes,
              updatedAt = System.currentTimeMillis(),
            ),
          )
        },
        modifier = Modifier.testTag("spec_save_btn"),
      ) { Text(strings.save) }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) { Text(strings.cancel) }
    },
  )
}

@Composable
private fun SpecRow(
  label: String,
  value: String,
  mono: Boolean = false,
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 8.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.Top,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.weight(1f),
    )
    Spacer(modifier = Modifier.size(12.dp))
    Text(
      text = value,
      style = if (mono) {
        MaterialTheme.typography.bodyMedium.copy(fontFamily = MonoFontFamily, fontWeight = FontWeight.Medium)
      } else {
        MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
      },
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Composable
private fun SpecDivider() {
  HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
}
