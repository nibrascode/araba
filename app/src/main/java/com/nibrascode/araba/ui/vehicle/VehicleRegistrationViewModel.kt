package com.nibrascode.araba.ui.vehicle

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.nibrascode.araba.core.datastore.UserPreferencesRepository
import com.nibrascode.araba.core.i18n.FormattingUtils
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.VehicleTechnicalSpecs
import com.nibrascode.araba.core.scanner.PendingScanHandoff
import com.nibrascode.araba.core.scanner.SmartScannerManager
import com.nibrascode.araba.core.storage.PrivateImageStorage
import com.nibrascode.araba.data.catalog.VehicleCatalog
import com.nibrascode.araba.data.repository.VehicleRepository
import com.nibrascode.araba.data.repository.VehicleTechSpecRepository
import com.nibrascode.araba.navigation.AppRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class RegistrationErrorKey {
  MANUFACTURER_REQUIRED,
  MODEL_REQUIRED,
  YEAR_INVALID,
  PLATE_REQUIRED,
  ODOMETER_INVALID,
  VIN_INVALID,
  ENGINE_CAPACITY_INVALID,
  PRICE_INVALID,
}

data class VehicleFormState(
  val isLoading: Boolean = true,
  val isEditMode: Boolean = false,
  val vehicleId: Long = 0L,
  val manufacturer: String = "",
  val model: String = "",
  val modelYear: String = "",
  val assemblyCountry: String = "",
  val trim: String = "",
  val vin: String = "",
  val registrationPlate: String = "",
  val engineType: String = "",
  val engineCapacityCc: String = "",
  val fuelType: FuelType = FuelType.PETROL,
  val transmission: TransmissionType = TransmissionType.AUTOMATIC,
  val currentOdometerKm: String = "",
  val purchaseDateMillis: Long? = null,
  val purchasePrice: String = "",
  val currency: CurrencyCode = CurrencyCode.SAR,
  val imagePath: String? = null,
  val isPrimary: Boolean = false,
  val isArchived: Boolean = false,
  val notes: String = "",
  val errors: Map<String, RegistrationErrorKey> = emptyMap(),
  val isSaving: Boolean = false,
  val savedVehicleId: Long? = null,
)

@HiltViewModel
class VehicleRegistrationViewModel @Inject constructor(
  savedStateHandle: SavedStateHandle,
  private val vehicleRepository: VehicleRepository,
  private val techSpecRepository: VehicleTechSpecRepository,
  private val preferencesRepository: UserPreferencesRepository,
  private val privateImageStorage: PrivateImageStorage,
  private val scannerManager: SmartScannerManager,
  private val pendingScanHandoff: PendingScanHandoff,
) : ViewModel() {

  private val route = savedStateHandle.toRoute<AppRoute.VehicleRegistration>()
  private val _uiState = MutableStateFlow(VehicleFormState())
  val uiState: StateFlow<VehicleFormState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      val prefs = preferencesRepository.preferences.first()
      val defaultCurrency = prefs.defaultCurrency
      val distanceUnit = prefs.distanceUnit
      val editId = route.vehicleId
      val pendingVin = pendingScanHandoff.consumeVin()
      if (editId != null) {
        val vehicle = vehicleRepository.getVehicle(editId)
        if (vehicle != null) {
          _uiState.value = VehicleFormState(
            isLoading = false,
            isEditMode = true,
            vehicleId = vehicle.id,
            manufacturer = vehicle.manufacturer.ifBlank { pendingVin?.suggestedManufacturer.orEmpty() },
            model = vehicle.model,
            modelYear = vehicle.modelYear.toString(),
            assemblyCountry = vehicle.assemblyCountry,
            trim = vehicle.trim,
            vin = pendingVin?.vin ?: vehicle.vin,
            registrationPlate = vehicle.registrationPlate,
            engineType = vehicle.engineType,
            engineCapacityCc = vehicle.engineCapacityCc?.toString() ?: "",
            fuelType = vehicle.fuelType,
            transmission = vehicle.transmission,
            currentOdometerKm = FormattingUtils.kmToDisplayValue(vehicle.currentOdometerKm, distanceUnit).toString(),
            purchaseDateMillis = vehicle.purchaseDateMillis,
            purchasePrice = vehicle.purchasePrice?.let {
              if (it % 1.0 == 0.0) it.toLong().toString() else it.toString()
            } ?: "",
            currency = vehicle.currency,
            imagePath = vehicle.imagePath,
            isPrimary = vehicle.isPrimary,
            isArchived = vehicle.isArchived,
            notes = vehicle.notes,
          )
          return@launch
        }
      }
      _uiState.value = VehicleFormState(
        isLoading = false,
        isEditMode = false,
        vin = pendingVin?.vin.orEmpty(),
        manufacturer = pendingVin?.suggestedManufacturer.orEmpty(),
        modelYear = pendingVin?.suggestedYear?.toString().orEmpty(),
        currency = defaultCurrency,
      )
    }
  }

  fun onManufacturerChange(value: String) = _uiState.update {
    it.copy(manufacturer = value, errors = it.errors - "manufacturer")
  }

  fun onModelChange(value: String) = _uiState.update {
    it.copy(model = value, errors = it.errors - "model")
  }

  fun onModelYearChange(value: String) {
    if (value.all { ch -> ch.isDigit() } && value.length <= 4) {
      _uiState.update { it.copy(modelYear = value, errors = it.errors - "year") }
    }
  }

  fun onAssemblyCountryChange(value: String) = _uiState.update { it.copy(assemblyCountry = value) }

  fun applyCatalogModelSelection(
    manufacturer: String,
    model: String,
    modelYear: Int? = null,
  ) {
    val specs = VehicleCatalog.resolveModelSpecs(manufacturer, model, modelYear) ?: return
    _uiState.update { state ->
      state.copy(
        engineType = com.nibrascode.araba.data.catalog.EngineTypePresets.defaultFor(
          manufacturer,
          model,
          state.engineType,
          specs.fuelType,
        ),
        engineCapacityCc = specs.engineCapacityCc?.toString() ?: "",
        fuelType = specs.fuelType,
        transmission = specs.transmission,
        errors = state.errors - "capacity",
      )
    }
  }

  fun onTrimChange(value: String) = _uiState.update { it.copy(trim = value) }

  fun onVinChange(value: String) {
    val clean = value.uppercase().filter { ch -> ch.isLetterOrDigit() }.take(17)
    _uiState.update { it.copy(vin = clean, errors = it.errors - "vin") }
  }

  fun onPlateChange(value: String) = _uiState.update {
    it.copy(registrationPlate = value.uppercase(), errors = it.errors - "plate")
  }

  fun onEngineTypeChange(value: String) = _uiState.update { it.copy(engineType = value) }

  fun onEngineCapacityChange(value: String) {
    if (value.all { ch -> ch.isDigit() } && value.length <= 5) {
      _uiState.update { it.copy(engineCapacityCc = value, errors = it.errors - "capacity") }
    }
  }

  fun onFuelTypeChange(value: FuelType) = _uiState.update { it.copy(fuelType = value) }

  fun onTransmissionChange(value: TransmissionType) = _uiState.update { it.copy(transmission = value) }

  fun onOdometerChange(value: String) {
    if (value.all { ch -> ch.isDigit() } && value.length <= 8) {
      _uiState.update { it.copy(currentOdometerKm = value, errors = it.errors - "odometer") }
    }
  }

  fun onPurchaseDateChange(millis: Long?) = _uiState.update { it.copy(purchaseDateMillis = millis) }

  fun onPurchasePriceChange(value: String) {
    if (value.isEmpty() || value.matches(Regex("^\\d{0,9}(\\.\\d{0,2})?$"))) {
      _uiState.update { it.copy(purchasePrice = value, errors = it.errors - "price") }
    }
  }

  fun onCurrencyChange(value: CurrencyCode) = _uiState.update { it.copy(currency = value) }

  fun onNotesChange(value: String) = _uiState.update { it.copy(notes = value) }

  fun onPrimaryChange(value: Boolean) = _uiState.update { it.copy(isPrimary = value) }

  fun onPhotoPicked(uri: Uri?) {
    if (uri == null) return
    viewModelScope.launch {
      val path = privateImageStorage.copyFromUri(uri)
      if (path != null) {
        _uiState.update { it.copy(imagePath = path) }
      }
    }
  }

  fun createTempVinCameraUri(): Uri = scannerManager.createTempCameraUri("vin_scan")

  fun scanVinFromUri(uri: Uri?) {
    if (uri == null) return
    viewModelScope.launch {
      val result = scannerManager.scanImageUri(uri).getOrNull() ?: return@launch
      val parsed = result.vinResult ?: return@launch
      _uiState.update { state ->
        state.copy(
          vin = parsed.vin,
          manufacturer = state.manufacturer.ifBlank { parsed.suggestedManufacturer.orEmpty() },
          modelYear = state.modelYear.ifBlank { parsed.suggestedYear?.toString().orEmpty() },
          errors = state.errors - "vin" - "manufacturer" - "year",
        )
      }
    }
  }

  fun removePhoto() {
    _uiState.update { it.copy(imagePath = null) }
  }

  fun save() {
    val state = _uiState.value
    val errors = validate(state)
    if (errors.isNotEmpty()) {
      _uiState.update { it.copy(errors = errors) }
      return
    }

    viewModelScope.launch {
      _uiState.update { it.copy(isSaving = true) }
      val distanceUnit = preferencesRepository.preferences.first().distanceUnit
      val odometerKm = FormattingUtils.displayValueToKm(state.currentOdometerKm.toInt(), distanceUnit)
      val vehicle = Vehicle(
        id = state.vehicleId,
        manufacturer = state.manufacturer.trim(),
        model = state.model.trim(),
        modelYear = state.modelYear.toInt(),
        assemblyCountry = state.assemblyCountry.trim(),
        trim = state.trim.trim(),
        vin = state.vin.trim().uppercase(),
        registrationPlate = state.registrationPlate.trim().uppercase(),
        engineType = com.nibrascode.araba.data.catalog.EngineTypePresets.normalize(state.engineType) ?: state.engineType.trim(),
        engineCapacityCc = state.engineCapacityCc.toIntOrNull(),
        fuelType = state.fuelType,
        transmission = state.transmission,
        currentOdometerKm = odometerKm,
        purchaseDateMillis = state.purchaseDateMillis,
        purchasePrice = state.purchasePrice.toDoubleOrNull(),
        currency = state.currency,
        imagePath = state.imagePath,
        isArchived = state.isArchived,
        isPrimary = state.isPrimary,
        notes = state.notes.trim(),
      )
      val id = vehicleRepository.saveVehicle(vehicle)
      if (techSpecRepository.observeForVehicle(id).first() == null) {
        VehicleCatalog.resolveModelSpecs(
          make = vehicle.manufacturer,
          model = vehicle.model,
          modelYear = vehicle.modelYear,
          fuelOverride = vehicle.fuelType,
          transmissionOverride = vehicle.transmission,
        )?.let { specs ->
          techSpecRepository.saveSpecs(
            VehicleTechnicalSpecs(
              vehicleId = id,
              oilViscosity = specs.oilViscosity,
              oilCapacityLiters = specs.oilCapacityLiters,
              coolantSpec = specs.coolantSpec,
              brakeFluidSpec = specs.brakeFluidSpec,
              notes = "${specs.bodyStyle} • ${specs.horsePowerRange} • ${specs.drivetrain} • ${specs.tireSizes}",
            ),
          )
        }
      }
      if (vehicle.isPrimary) {
        preferencesRepository.setSelectedVehicleId(id)
      }
      _uiState.update { it.copy(isSaving = false, savedVehicleId = id) }
    }
  }

  companion object {
    private val vinRegex = Regex("^[A-HJ-NPR-Z0-9]{17}$")

    fun validate(state: VehicleFormState): Map<String, RegistrationErrorKey> {
      val errors = mutableMapOf<String, RegistrationErrorKey>()
      if (state.manufacturer.isBlank()) {
        errors["manufacturer"] = RegistrationErrorKey.MANUFACTURER_REQUIRED
      }
      if (state.model.isBlank()) {
        errors["model"] = RegistrationErrorKey.MODEL_REQUIRED
      }
      val year = state.modelYear.toIntOrNull()
      if (year == null || year !in 1950..2030) {
        errors["year"] = RegistrationErrorKey.YEAR_INVALID
      }
      if (state.registrationPlate.isBlank()) {
        errors["plate"] = RegistrationErrorKey.PLATE_REQUIRED
      }
      val odo = state.currentOdometerKm.toIntOrNull()
      if (odo == null || odo < 0) {
        errors["odometer"] = RegistrationErrorKey.ODOMETER_INVALID
      }
      if (state.vin.isNotBlank() && !vinRegex.matches(state.vin.trim().uppercase())) {
        errors["vin"] = RegistrationErrorKey.VIN_INVALID
      }
      if (state.engineCapacityCc.isNotBlank()) {
        val cc = state.engineCapacityCc.toIntOrNull()
        if (cc == null || cc <= 0) {
          errors["capacity"] = RegistrationErrorKey.ENGINE_CAPACITY_INVALID
        }
      }
      if (state.purchasePrice.isNotBlank()) {
        val price = state.purchasePrice.toDoubleOrNull()
        if (price == null || price < 0.0) {
          errors["price"] = RegistrationErrorKey.PRICE_INVALID
        }
      }
      return errors
    }
  }
}
