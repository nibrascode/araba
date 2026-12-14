package com.nibrascode.araba.ui.vehicle

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CarCareTopBar
import com.nibrascode.araba.core.designsystem.CompactOutlinedPickerField
import com.nibrascode.araba.core.designsystem.PickerOption
import com.nibrascode.araba.core.designsystem.SectionHeader
import com.nibrascode.araba.core.designsystem.VehicleHeroPhoto
import com.nibrascode.araba.core.i18n.AppStrings
import com.nibrascode.araba.core.i18n.FormattingUtils
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehicleRegistrationScreen(
  preferences: UserPreferences,
  onNavigateBack: () -> Unit,
  onSaved: (Long) -> Unit,
  viewModel: VehicleRegistrationViewModel = hiltViewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val strings = LocalAppStrings.current
  var showDatePicker by remember { mutableStateOf(false) }

  LaunchedEffect(uiState.savedVehicleId) {
    uiState.savedVehicleId?.let { id ->
      onSaved(id)
    }
  }

  var pendingVinUri by remember { mutableStateOf<Uri?>(null) }

  val photoPickerLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia(),
    onResult = viewModel::onPhotoPicked,
  )

  val vinPickerLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia(),
    onResult = viewModel::scanVinFromUri,
  )

  val vinCameraLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.TakePicture(),
  ) { ok ->
    val uri = pendingVinUri
    if (ok && uri != null) viewModel.scanVinFromUri(uri)
  }

  if (showDatePicker) {
    val datePickerState = rememberDatePickerState(
      initialSelectedDateMillis = uiState.purchaseDateMillis,
    )
    DatePickerDialog(
      onDismissRequest = { showDatePicker = false },
      confirmButton = {
        TextButton(
          onClick = {
            viewModel.onPurchaseDateChange(datePickerState.selectedDateMillis)
            showDatePicker = false
          },
        ) {
          Text(strings.confirm)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDatePicker = false }) {
          Text(strings.cancel)
        }
      },
    ) {
      DatePicker(state = datePickerState)
    }
  }

  Scaffold(
    topBar = {
      CarCareTopBar(
        title = if (uiState.isEditMode) strings.regEditTitle else strings.regAddTitle,
        onNavigateBack = onNavigateBack,
      )
    },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
          CircularProgressIndicator()
        }
      } else {
        Column(
          modifier = Modifier
            .widthIn(max = 680.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          // Compact Photo Picker Card
          CarCareSurfaceCard {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = strings.regVehiclePhoto,
                style = MaterialTheme.typography.titleSmall,
              )
              Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(
                  onClick = {
                    photoPickerLauncher.launch(
                      PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                    )
                  },
                  modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("reg_pick_photo"),
                ) {
                  Icon(imageVector = Icons.Default.PhotoLibrary, contentDescription = null)
                  Spacer(modifier = Modifier.padding(3.dp))
                  Text(strings.regPickPhoto)
                }
                if (uiState.imagePath != null) {
                  TextButton(
                    onClick = viewModel::removePhoto,
                    modifier = Modifier.minimumInteractiveComponentSize(),
                  ) {
                    Text(strings.regRemovePhoto, color = MaterialTheme.colorScheme.error)
                  }
                }
              }
            }
            Spacer(modifier = Modifier.height(6.dp))
            VehicleHeroPhoto(
              imagePath = uiState.imagePath,
              contentDescription = strings.regVehiclePhoto,
              modifier = Modifier
                .fillMaxWidth()
                .height(136.dp),
            )
          }

          // Identity Section
          SectionHeader(title = strings.regSectionIdentity)
          CarCareSurfaceCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              val catalogMakes = com.nibrascode.araba.data.catalog.VehicleCatalog.catalog
              val availableModels = remember(uiState.manufacturer) {
                com.nibrascode.araba.data.catalog.VehicleCatalog.modelsForMake(uiState.manufacturer)
              }
              val availableYears = remember(uiState.manufacturer, uiState.model) {
                com.nibrascode.araba.data.catalog.VehicleCatalog.yearsFor(uiState.manufacturer, uiState.model)
              }
              val modelProductionCountries = remember(uiState.manufacturer, uiState.model) {
                com.nibrascode.araba.data.catalog.VehicleCatalog.assemblyCountriesFor(uiState.manufacturer, uiState.model)
              }
              // Only the countries where this make/model is actually built (catalog data).
              val productionCountryCodes = remember(uiState.manufacturer, uiState.model, uiState.assemblyCountry) {
                com.nibrascode.araba.data.catalog.VehicleCatalog.productionCountryOptions(
                  uiState.manufacturer,
                  uiState.model,
                  uiState.assemblyCountry,
                )
              }

              val makeOptions = remember(catalogMakes, uiState.manufacturer) {
                val baseOptions = catalogMakes.map { spec ->
                  val sub = spec.defaultAssemblyCountries.take(3).joinToString(" • ") { strings.assemblyCountryLabel(it) }
                  PickerOption(spec.manufacturer, spec.manufacturer, subtitle = sub)
                }
                if (uiState.manufacturer.isNotBlank() && catalogMakes.none { it.manufacturer.equals(uiState.manufacturer, ignoreCase = true) }) {
                  listOf(PickerOption(uiState.manufacturer, uiState.manufacturer)) + baseOptions
                } else {
                  baseOptions
                }
              }
              val modelOptions = remember(availableModels, uiState.manufacturer, uiState.model) {
                val list = availableModels.map { modelName ->
                  val modelSpec = com.nibrascode.araba.data.catalog.VehicleCatalog.findModelSpec(uiState.manufacturer, modelName)
                  val yearsLabel = modelSpec?.let { "${it.minYear}–${it.maxYear}" }
                  val countriesLabel = modelSpec?.assemblyCountries?.joinToString(", ") { strings.assemblyCountryLabel(it) }
                  val sub = listOfNotNull(yearsLabel, countriesLabel).joinToString(" • ").ifBlank { null }
                  PickerOption(modelName, modelName, subtitle = sub)
                }
                if (uiState.model.isNotBlank() && availableModels.none { it.equals(uiState.model, ignoreCase = true) }) {
                  listOf(PickerOption(uiState.model, uiState.model)) + list
                } else {
                  list
                }
              }
              val yearOptions = remember(availableYears, uiState.modelYear, preferences.numeralStyle) {
                val parsed = uiState.modelYear.toIntOrNull()
                val mergedYears = if (parsed != null && parsed !in availableYears) {
                  listOf(parsed) + availableYears
                } else {
                  availableYears
                }
                mergedYears.map { y ->
                  PickerOption(
                    value = y.toString(),
                    label = FormattingUtils.formatInt(y, preferences.numeralStyle, withGrouping = false),
                  )
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                CompactOutlinedPickerField(
                  label = strings.regManufacturer,
                  selectedValueText = uiState.manufacturer.ifBlank { strings.quickPickMake },
                  options = makeOptions,
                  selectedValue = uiState.manufacturer,
                  searchable = true,
                  error = errorText(uiState.errors["manufacturer"], strings),
                  onSelect = { chosenMake ->
                    viewModel.onManufacturerChange(chosenMake)
                    val spec = com.nibrascode.araba.data.catalog.VehicleCatalog.findMakeSpec(chosenMake)
                    if (spec != null) {
                      viewModel.onFuelTypeChange(spec.typicalFuelType)
                      val currentModelValid = spec.models.any { it.name.equals(uiState.model, ignoreCase = true) }
                      if (!currentModelValid) {
                        viewModel.onModelChange("")
                      } else {
                        viewModel.applyCatalogModelSelection(
                          chosenMake,
                          uiState.model,
                          uiState.modelYear.toIntOrNull(),
                        )
                      }
                      val allowedCountries = if (currentModelValid) {
                        com.nibrascode.araba.data.catalog.VehicleCatalog.assemblyCountriesFor(chosenMake, uiState.model)
                      } else {
                        spec.defaultAssemblyCountries
                      }
                      if (allowedCountries.size == 1) {
                        viewModel.onAssemblyCountryChange(allowedCountries.first())
                      } else if (uiState.assemblyCountry.isNotBlank() && uiState.assemblyCountry !in allowedCountries) {
                        viewModel.onAssemblyCountryChange("")
                      }
                    }
                  },
                  fieldTestTag = "reg_quick_make_picker",
                  modifier = Modifier.weight(1f),
                )
                CompactOutlinedPickerField(
                  label = strings.regModel,
                  selectedValueText = when {
                    uiState.model.isNotBlank() -> uiState.model
                    uiState.manufacturer.isBlank() -> strings.quickPickMake
                    else -> strings.quickPickModel
                  },
                  options = modelOptions,
                  selectedValue = uiState.model,
                  searchable = true,
                  enabled = uiState.manufacturer.isNotBlank() && modelOptions.isNotEmpty(),
                  error = errorText(uiState.errors["model"], strings),
                  onSelect = { chosenModel ->
                    viewModel.onModelChange(chosenModel)
                    viewModel.applyCatalogModelSelection(
                      uiState.manufacturer,
                      chosenModel,
                      uiState.modelYear.toIntOrNull(),
                    )
                    val modelSpec = com.nibrascode.araba.data.catalog.VehicleCatalog.findModelSpec(uiState.manufacturer, chosenModel)
                    if (modelSpec != null) {
                      val currentYear = uiState.modelYear.toIntOrNull()
                      if (currentYear != null && currentYear !in modelSpec.minYear..modelSpec.maxYear) {
                        viewModel.onModelYearChange("")
                      }
                      if (modelSpec.assemblyCountries.size == 1) {
                        viewModel.onAssemblyCountryChange(modelSpec.assemblyCountries.first())
                      } else if (uiState.assemblyCountry.isBlank() || uiState.assemblyCountry !in modelSpec.assemblyCountries) {
                        viewModel.onAssemblyCountryChange(modelSpec.assemblyCountries.firstOrNull().orEmpty())
                      }
                    }
                  },
                  fieldTestTag = "reg_quick_model_picker",
                  modifier = Modifier.weight(1f),
                )
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                CompactOutlinedPickerField(
                  label = strings.regModelYear,
                  selectedValueText = uiState.modelYear.toIntOrNull()?.let { y ->
                    FormattingUtils.formatInt(y, preferences.numeralStyle, withGrouping = false)
                  } ?: strings.quickPickYear,
                  options = yearOptions,
                  selectedValue = uiState.modelYear,
                  searchable = true,
                  error = errorText(uiState.errors["year"], strings),
                  onSelect = { chosenYear ->
                    viewModel.onModelYearChange(chosenYear)
                    if (uiState.manufacturer.isNotBlank() && uiState.model.isNotBlank()) {
                      viewModel.applyCatalogModelSelection(
                        uiState.manufacturer,
                        uiState.model,
                        chosenYear.toIntOrNull(),
                      )
                    }
                  },
                  fieldTestTag = "reg_quick_year_picker",
                  modifier = Modifier.weight(1f),
                )
                CompactOutlinedPickerField(
                  label = strings.regAssemblyCountry,
                  selectedValueText = if (uiState.assemblyCountry.isBlank()) {
                    strings.profileNotSpecified
                  } else {
                    strings.assemblyCountryLabel(uiState.assemblyCountry)
                  },
                  options = productionCountryCodes.map { countryCode ->
                    PickerOption(
                      value = countryCode,
                      label = strings.assemblyCountryLabel(countryCode),
                    )
                  },
                  selectedValue = uiState.assemblyCountry,
                  searchable = productionCountryCodes.size > 8,
                  enabled = productionCountryCodes.isNotEmpty(),
                  onSelect = viewModel::onAssemblyCountryChange,
                  fieldTestTag = "reg_assembly_country_picker",
                  modifier = Modifier.weight(1f),
                )
              }
              if (uiState.model.isNotBlank() && modelProductionCountries.size > 1) {
                Text(
                  text = "${strings.regAssemblyMultiCountryHint}: ${
                    modelProductionCountries.joinToString(", ") { strings.assemblyCountryLabel(it) }
                  }",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
              val resolvedSpecs = remember(uiState.manufacturer, uiState.model, uiState.modelYear, uiState.fuelType, uiState.transmission) {
                com.nibrascode.araba.data.catalog.VehicleCatalog.resolveModelSpecs(
                  make = uiState.manufacturer,
                  model = uiState.model,
                  modelYear = uiState.modelYear.toIntOrNull(),
                  fuelOverride = uiState.fuelType,
                  transmissionOverride = uiState.transmission,
                )
              }
              if (resolvedSpecs != null) {
                androidx.compose.material3.Surface(
                  shape = MaterialTheme.shapes.medium,
                  color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_model_specs_preview"),
                ) {
                  Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Text(
                      text = strings.regModelSpecsTitle,
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                      text = "${strings.regBodyStyleLabel}: ${resolvedSpecs.bodyStyle} • ${resolvedSpecs.yearRangeLabel}",
                      style = MaterialTheme.typography.bodySmall,
                    )
                    Text(
                      text = "${strings.regEngineType}: ${resolvedSpecs.engineSummary} • ${strings.regHorsepowerLabel}: ${resolvedSpecs.horsePowerRange}",
                      style = MaterialTheme.typography.bodySmall,
                    )
                    Text(
                      text = "${strings.regDrivetrainLabel}: ${resolvedSpecs.drivetrain} • ${strings.techSpecOilViscosity}: ${resolvedSpecs.oilViscosity} (${resolvedSpecs.oilCapacityLiters})",
                      style = MaterialTheme.typography.bodySmall,
                    )
                    Text(
                      text = "${strings.regTireSizesLabel}: ${resolvedSpecs.tireSizes}",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
              }

              FormField(
                value = uiState.trim,
                onValueChange = viewModel::onTrimChange,
                label = strings.regTrim,
                testTag = "reg_trim",
                capitalization = KeyboardCapitalization.Words,
              )
              FormField(
                value = uiState.registrationPlate,
                onValueChange = viewModel::onPlateChange,
                label = strings.regPlate,
                error = errorText(uiState.errors["plate"], strings),
                testTag = "reg_plate",
                capitalization = KeyboardCapitalization.Characters,
              )
              FormField(
                value = uiState.vin,
                onValueChange = viewModel::onVinChange,
                label = strings.regVin,
                error = errorText(uiState.errors["vin"], strings),
                testTag = "reg_vin",
                capitalization = KeyboardCapitalization.Characters,
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                OutlinedButton(
                  onClick = {
                    vinPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                  },
                  modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("reg_scan_vin_gallery"),
                ) {
                  Icon(Icons.Default.QrCodeScanner, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.size(4.dp))
                  Text(strings.scannerModeVin, maxLines = 1)
                }
                OutlinedButton(
                  onClick = {
                    val uri = viewModel.createTempVinCameraUri()
                    pendingVinUri = uri
                    vinCameraLauncher.launch(uri)
                  },
                  modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("reg_scan_vin_camera"),
                ) {
                  Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.size(4.dp))
                  Text(strings.scannerCameraBtn, maxLines = 1)
                }
              }
            }
          }

          // Powertrain & Odometer Section
          SectionHeader(title = strings.regSectionPowertrain)
          CarCareSurfaceCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              val engineOtherSentinel = "__engine_other__"
              val engineModelVariants = remember(uiState.manufacturer, uiState.model) {
                com.nibrascode.araba.data.catalog.EngineTypePresets.variantsFor(uiState.manufacturer, uiState.model)
              }
              var engineCustomMode by remember { mutableStateOf(false) }
              val engineCurrent = uiState.engineType.trim()
              val engineKnownValues = com.nibrascode.araba.data.catalog.EngineTypePresets.presets + engineModelVariants
              // A saved value is mapped to a preset when it is a known/legacy spelling ("benzin", "Dizel" ...).
              val engineSelectedValue = engineKnownValues.firstOrNull { it.equals(engineCurrent, ignoreCase = true) }
                ?: com.nibrascode.araba.data.catalog.EngineTypePresets.normalize(engineCurrent)
                ?: ""
              val engineIsLegacy = engineCurrent.isNotEmpty() && engineSelectedValue.isEmpty()
              val showCustomEngine = engineCustomMode || engineIsLegacy
              FormField(
                value = uiState.currentOdometerKm,
                onValueChange = viewModel::onOdometerChange,
                label = if (preferences.distanceUnit == DistanceUnit.MILES) {
                  strings.regOdometerMi
                } else {
                  strings.regOdometerKm
                },
                error = errorText(uiState.errors["odometer"], strings),
                keyboardType = KeyboardType.Number,
                testTag = "reg_odometer",
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                CompactOutlinedPickerField(
                  label = strings.regEngineType,
                  selectedValueText = when {
                    showCustomEngine -> engineCurrent.ifBlank { strings.engineTypeOtherLabel() }
                    engineCurrent.isBlank() -> strings.profileNotSpecified
                    else -> strings.engineTypeLabel(engineCurrent)
                  },
                  options = buildList {
                    engineModelVariants.forEach { variant ->
                      add(PickerOption(variant, variant, subtitle = strings.engineTypeModelVariantLabel()))
                    }
                    com.nibrascode.araba.data.catalog.EngineTypePresets.presets
                      .filterNot { preset -> engineModelVariants.any { it.equals(preset, ignoreCase = true) } }
                      .forEach { preset -> add(PickerOption(preset, strings.engineTypeLabel(preset))) }
                    add(PickerOption(engineOtherSentinel, strings.engineTypeOtherLabel()))
                  },
                  selectedValue = if (showCustomEngine) engineOtherSentinel else engineSelectedValue,
                  onSelect = { chosen ->
                    if (chosen == engineOtherSentinel) {
                      engineCustomMode = true
                      if (!engineIsLegacy) viewModel.onEngineTypeChange("")
                    } else {
                      engineCustomMode = false
                      viewModel.onEngineTypeChange(chosen)
                    }
                  },
                  fieldTestTag = "reg_engine_type",
                  modifier = Modifier.weight(1.25f),
                )
                FormField(
                  value = uiState.engineCapacityCc,
                  onValueChange = viewModel::onEngineCapacityChange,
                  label = strings.regEngineCapacity,
                  error = errorText(uiState.errors["capacity"], strings),
                  keyboardType = KeyboardType.Number,
                  testTag = "reg_engine_capacity",
                  modifier = Modifier.weight(1f),
                )
              }
              if (showCustomEngine) {
                FormField(
                  value = uiState.engineType,
                  onValueChange = viewModel::onEngineTypeChange,
                  label = strings.regEngineType,
                  testTag = "reg_engine_type_custom",
                )
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                CompactOutlinedPickerField(
                  label = strings.regFuelType,
                  selectedValueText = strings.fuelLabel(uiState.fuelType),
                  options = FuelType.entries.map { PickerOption(it, strings.fuelLabel(it)) },
                  selectedValue = uiState.fuelType,
                  onSelect = viewModel::onFuelTypeChange,
                  fieldTestTag = "reg_fuel_picker",
                  modifier = Modifier.weight(1f),
                )
                CompactOutlinedPickerField(
                  label = strings.regTransmission,
                  selectedValueText = strings.transmissionLabel(uiState.transmission),
                  options = TransmissionType.entries.map { PickerOption(it, strings.transmissionLabel(it)) },
                  selectedValue = uiState.transmission,
                  onSelect = viewModel::onTransmissionChange,
                  fieldTestTag = "reg_transmission_picker",
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }

          // Ownership & Notes Section
          SectionHeader(title = strings.regSectionOwnership)
          CarCareSurfaceCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              val dateDisplay = uiState.purchaseDateMillis?.let {
                FormattingUtils.formatDate(it, preferences.language, preferences.numeralStyle)
              } ?: strings.regSelectDate

              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                OutlinedButton(
                  onClick = { showDatePicker = true },
                  modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("reg_purchase_date_button"),
                ) {
                  Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null)
                  Spacer(modifier = Modifier.padding(4.dp))
                  Text("${strings.regPurchaseDate}: $dateDisplay")
                }
                if (uiState.purchaseDateMillis != null) {
                  IconButton(
                    onClick = { viewModel.onPurchaseDateChange(null) },
                    modifier = Modifier.minimumInteractiveComponentSize(),
                  ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = strings.regClearDate)
                  }
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top,
              ) {
                FormField(
                  value = uiState.purchasePrice,
                  onValueChange = viewModel::onPurchasePriceChange,
                  label = strings.regPurchasePrice,
                  error = errorText(uiState.errors["price"], strings),
                  keyboardType = KeyboardType.Decimal,
                  testTag = "reg_purchase_price",
                  modifier = Modifier.weight(1.4f),
                )
                CompactOutlinedPickerField(
                  label = strings.regCurrency,
                  selectedValueText = uiState.currency.code,
                  options = CurrencyCode.entries.map { PickerOption(it, it.code) },
                  selectedValue = uiState.currency,
                  onSelect = viewModel::onCurrencyChange,
                  fieldTestTag = "reg_currency_picker",
                  modifier = Modifier.weight(1f),
                )
              }

              OutlinedTextField(
                value = uiState.notes,
                onValueChange = viewModel::onNotesChange,
                label = { Text(strings.regNotes) },
                minLines = 2,
                maxLines = 4,
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("reg_notes"),
              )

              if (!uiState.isArchived) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = strings.regPrimaryToggle,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f),
                  )
                  Switch(
                    checked = uiState.isPrimary,
                    onCheckedChange = viewModel::onPrimaryChange,
                    modifier = Modifier.testTag("reg_primary_switch"),
                  )
                }
              }
            }
          }

          Button(
            onClick = viewModel::save,
            enabled = !uiState.isSaving,
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .testTag("reg_save_button"),
            contentPadding = PaddingValues(vertical = 15.dp),
          ) {
            Text(
              text = if (uiState.isEditMode) strings.regUpdateVehicle else strings.regSaveVehicle,
              style = MaterialTheme.typography.titleMedium,
            )
          }
          Spacer(modifier = Modifier.height(12.dp))
        }
      }
    }
  }
}

@Composable
private fun FormField(
  value: String,
  onValueChange: (String) -> Unit,
  label: String,
  error: String? = null,
  keyboardType: KeyboardType = KeyboardType.Text,
  capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  OutlinedTextField(
    value = value,
    onValueChange = onValueChange,
    label = { Text(label) },
    isError = error != null,
    supportingText = error?.let { msg -> { Text(msg) } },
    singleLine = true,
    keyboardOptions = KeyboardOptions(
      keyboardType = keyboardType,
      capitalization = capitalization,
    ),
    modifier = modifier
      .fillMaxWidth()
      .testTag(testTag),
  )
}

private fun errorText(key: RegistrationErrorKey?, strings: AppStrings): String? = when (key) {
  RegistrationErrorKey.MANUFACTURER_REQUIRED -> strings.errManufacturerRequired
  RegistrationErrorKey.MODEL_REQUIRED -> strings.errModelRequired
  RegistrationErrorKey.YEAR_INVALID -> strings.errYearInvalid
  RegistrationErrorKey.PLATE_REQUIRED -> strings.errPlateRequired
  RegistrationErrorKey.ODOMETER_INVALID -> strings.errOdometerInvalid
  RegistrationErrorKey.VIN_INVALID -> strings.errVinInvalid
  RegistrationErrorKey.ENGINE_CAPACITY_INVALID -> strings.errEngineCapacityInvalid
  RegistrationErrorKey.PRICE_INVALID -> strings.errPriceInvalid
  null -> null
}
