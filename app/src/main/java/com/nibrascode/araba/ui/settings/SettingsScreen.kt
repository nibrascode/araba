package com.nibrascode.araba.ui.settings

import com.nibrascode.araba.core.designsystem.PermissionPurpose
import com.nibrascode.araba.core.designsystem.rememberPermissionDisclosure
import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.BluetoothConnected
import androidx.compose.material.icons.filled.Brightness6
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Pin
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CarCareTopBar
import com.nibrascode.araba.core.designsystem.CompactPickerRow
import com.nibrascode.araba.core.designsystem.PickerOption
import com.nibrascode.araba.core.designsystem.SectionHeader
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.BluetoothPairedDevice
import com.nibrascode.araba.core.model.CountryRegion
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.NumeralStyle
import com.nibrascode.araba.core.model.ThemeMode
import com.nibrascode.araba.core.model.UserPreferences
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
  preferences: UserPreferences,
  onSelectTheme: (ThemeMode) -> Unit,
  onSelectCountry: (CountryRegion) -> Unit,
  onSelectLanguage: (AppLanguage) -> Unit,
  onSelectDistanceUnit: (DistanceUnit) -> Unit,
  onSelectNumeralStyle: (NumeralStyle) -> Unit,
  onSelectCurrency: (CurrencyCode) -> Unit,
  onOpenAboutPrivacy: () -> Unit,
  onOpenOnboarding: () -> Unit,
  onToggleVaultLock: (Boolean) -> Unit = {},
  onToggleNotifications: (Boolean) -> Unit = {},
  onOpenBackup: () -> Unit = {},
  onToggleBtTrigger: (Boolean) -> Unit = {},
  onSelectBtDevice: (String, String) -> Unit = { _, _ -> },
  onNavigateBack: (() -> Unit)? = null,
) {
  val strings = LocalAppStrings.current
  val permissionDisclosure = rememberPermissionDisclosure()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  var showBtDevicePicker by remember { mutableStateOf(false) }
  var pairedDevices by remember { mutableStateOf<List<BluetoothPairedDevice>>(emptyList()) }
  var pendingBtAction by remember { mutableStateOf<String?>(null) }

  @SuppressLint("MissingPermission")
  fun loadPairedDevices(): List<BluetoothPairedDevice> {
    val manager = context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager
    val adapter = manager?.adapter ?: return emptyList()
    return runCatching {
      adapter.bondedDevices
        ?.map { dev ->
          BluetoothPairedDevice(
            name = dev.name?.takeIf { it.isNotBlank() } ?: dev.address,
            address = dev.address,
          )
        }
        ?.sortedBy { it.name.lowercase() }
        ?: emptyList()
    }.getOrDefault(emptyList())
  }

  fun hasBluetoothConnectPerm(): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true
    return ContextCompat.checkSelfPermission(
      context,
      Manifest.permission.BLUETOOTH_CONNECT,
    ) == PackageManager.PERMISSION_GRANTED
  }

  val btPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestMultiplePermissions(),
  ) { result ->
    val btGranted = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
      result[Manifest.permission.BLUETOOTH_CONNECT] == true || hasBluetoothConnectPerm()
    } else {
      true
    }
    if (btGranted) {
      when (pendingBtAction) {
        "toggle_on" -> {
          onToggleBtTrigger(true)
          pairedDevices = loadPairedDevices()
          if (preferences.btCarDeviceAddress.isNullOrBlank()) {
            showBtDevicePicker = true
          }
        }
        "pick_device" -> {
          pairedDevices = loadPairedDevices()
          showBtDevicePicker = true
        }
      }
    } else {
      scope.launch { snackbarHostState.showSnackbar(strings.btTriggerPermissionRequired) }
    }
    pendingBtAction = null
  }

  val notifPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission(),
  ) { granted ->
    onToggleNotifications(true)
    if (!granted) {
      scope.launch { snackbarHostState.showSnackbar(strings.reminderPermissionBannerTitle) }
    }
  }

  fun requestBtPermsFor(action: String) {
    pendingBtAction = action
    val perms = buildList {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        add(Manifest.permission.BLUETOOTH_CONNECT)
      }
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        add(Manifest.permission.POST_NOTIFICATIONS)
      }
    }.toTypedArray()
    if (perms.isEmpty()) {
      when (action) {
        "toggle_on" -> onToggleBtTrigger(true)
        "pick_device" -> {
          pairedDevices = loadPairedDevices()
          showBtDevicePicker = true
        }
      }
      pendingBtAction = null
    } else {
      permissionDisclosure.request(PermissionPurpose.BLUETOOTH, (perms).toList()) { btPermissionLauncher.launch(perms) }
    }
  }

  if (showBtDevicePicker) {
    AlertDialog(
      onDismissRequest = { showBtDevicePicker = false },
      title = { Text(strings.btTriggerSelectDeviceLabel) },
      text = {
        if (pairedDevices.isEmpty()) {
          Text(strings.btTriggerNoPairedDevices, style = MaterialTheme.typography.bodyMedium)
        } else {
          Column(
            modifier = Modifier
              .heightIn(max = 320.dp)
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            pairedDevices.forEach { dev ->
              val isSelected = dev.address.equals(preferences.btCarDeviceAddress, ignoreCase = true)
              Surface(
                onClick = {
                  onSelectBtDevice(dev.name, dev.address)
                  showBtDevicePicker = false
                },
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) {
                  MaterialTheme.colorScheme.primaryContainer
                } else {
                  MaterialTheme.colorScheme.surfaceContainerLow
                },
                border = BorderStroke(
                  1.dp,
                  if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier
                  .fillMaxWidth()
                  .minimumInteractiveComponentSize()
                  .testTag("bt_device_item_${dev.address}"),
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Text(dev.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                  Text(
                    dev.address,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      },
      confirmButton = {
        if (!preferences.btCarDeviceAddress.isNullOrBlank()) {
          TextButton(
            onClick = {
              onSelectBtDevice("", "")
              showBtDevicePicker = false
            },
            modifier = Modifier.testTag("bt_clear_device_btn"),
          ) {
            Text(strings.btTriggerClearDevice)
          }
        }
      },
      dismissButton = {
        TextButton(onClick = { showBtDevicePicker = false }) {
          Text(strings.cancel)
        }
      },
    )
  }

  val themeOptions = ThemeMode.entries.map { mode ->
    PickerOption(mode, strings.themeLabel(mode), testTag = "theme_option_${mode.key}")
  }
  val countryOptions = CountryRegion.entries.map { region ->
    PickerOption(
      value = region,
      label = strings.countryLabel(region),
      subtitle = "${region.defaultCurrency.code} • ${strings.distanceUnitLabel(region.defaultDistanceUnit)}",
      testTag = "country_option_${region.code}",
    )
  }
  val languageOptions = AppLanguage.entries.map { lang ->
    PickerOption(
      value = lang,
      label = lang.nativeName,
      subtitle = if (!lang.englishName.equals(lang.nativeName, ignoreCase = true)) lang.englishName else null,
      testTag = "lang_option_${lang.code}",
    )
  }
  val distanceOptions = DistanceUnit.entries.map { unit ->
    PickerOption(unit, strings.distanceUnitLabel(unit), testTag = "distance_option_${unit.key}")
  }
  val numeralOptions = listOf(
    PickerOption(NumeralStyle.WESTERN, strings.numeralWestern, testTag = "numeral_option_western"),
    PickerOption(NumeralStyle.ARABIC_INDIC, strings.numeralArabicIndic, testTag = "numeral_option_arabic_indic"),
  )
  val currencyOptions = CurrencyCode.entries.map { currency ->
    PickerOption(
      value = currency,
      label = currency.code,
      subtitle = if (preferences.language == AppLanguage.ARABIC) currency.symbolAr else currency.symbolEn,
    )
  }

  Scaffold(
    topBar = {
      CarCareTopBar(
        title = strings.settingsTitle,
        onNavigateBack = onNavigateBack,
      )
    },
    snackbarHost = { SnackbarHost(snackbarHostState) },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier = Modifier
          .widthIn(max = 680.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        SectionHeader(
          title = strings.settingsAppearanceSection,
          icon = Icons.Default.Palette,
        )
        CarCareSurfaceCard {
          CompactPickerRow(
            label = strings.settingsThemeLabel,
            selectedValueText = strings.themeLabel(preferences.themeMode),
            options = themeOptions,
            selectedValue = preferences.themeMode,
            onSelect = onSelectTheme,
            icon = Icons.Default.Brightness6,
            rowTestTag = "settings_theme_selector",
          )
        }

        SectionHeader(
          title = strings.settingsRegionSection,
          icon = Icons.Default.Public,
        )
        CarCareSurfaceCard {
          CompactPickerRow(
            label = strings.settingsCountryLabel,
            selectedValueText = strings.countryLabel(preferences.countryRegion),
            options = countryOptions,
            selectedValue = preferences.countryRegion,
            onSelect = onSelectCountry,
            icon = Icons.Default.Public,
            rowTestTag = "settings_country_selector",
            searchable = true,
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CompactPickerRow(
            label = strings.settingsLanguageLabel,
            selectedValueText = preferences.language.nativeName,
            options = languageOptions,
            selectedValue = preferences.language,
            onSelect = onSelectLanguage,
            icon = Icons.Default.Language,
            rowTestTag = "settings_language_selector",
            searchable = true,
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CompactPickerRow(
            label = strings.settingsDistanceUnitLabel,
            selectedValueText = if (preferences.distanceUnit == DistanceUnit.MILES) strings.unitMi else strings.unitKm,
            options = distanceOptions,
            selectedValue = preferences.distanceUnit,
            onSelect = onSelectDistanceUnit,
            icon = Icons.Default.Speed,
            rowTestTag = "settings_distance_selector",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CompactPickerRow(
            label = strings.settingsCurrencyLabel,
            selectedValueText = preferences.defaultCurrency.code,
            options = currencyOptions,
            selectedValue = preferences.defaultCurrency,
            onSelect = onSelectCurrency,
            icon = Icons.Default.AttachMoney,
            rowTestTag = "settings_currency_selector",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CompactPickerRow(
            label = strings.settingsNumeralLabel,
            selectedValueText = if (preferences.numeralStyle == NumeralStyle.WESTERN) {
              strings.numeralWestern
            } else {
              strings.numeralArabicIndic
            },
            options = numeralOptions,
            selectedValue = preferences.numeralStyle,
            onSelect = onSelectNumeralStyle,
            icon = Icons.Default.Pin,
            rowTestTag = "settings_numeral_selector",
          )
        }

        SectionHeader(
          title = strings.btTriggerSectionTitle,
          icon = Icons.Default.BluetoothConnected,
        )
        CarCareSurfaceCard {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
              Text(
                text = strings.btTriggerEnableLabel,
                style = MaterialTheme.typography.bodyMedium,
              )
              Text(
                text = strings.btTriggerEnableDesc,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Switch(
              checked = preferences.btTriggerEnabled,
              onCheckedChange = { enable ->
                if (enable) {
                  if (hasBluetoothConnectPerm()) {
                    onToggleBtTrigger(true)
                    pairedDevices = loadPairedDevices()
                    if (preferences.btCarDeviceAddress.isNullOrBlank()) {
                      showBtDevicePicker = true
                    }
                  } else {
                    requestBtPermsFor("toggle_on")
                  }
                } else {
                  onToggleBtTrigger(false)
                }
              },
              modifier = Modifier.testTag("settings_bt_trigger_switch"),
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .clickable {
                if (hasBluetoothConnectPerm()) {
                  pairedDevices = loadPairedDevices()
                  showBtDevicePicker = true
                } else {
                  requestBtPermsFor("pick_device")
                }
              }
              .padding(vertical = 10.dp)
              .testTag("settings_bt_device_picker"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
              Text(
                text = strings.btTriggerSelectDeviceLabel,
                style = MaterialTheme.typography.bodyMedium,
              )
              Text(
                text = preferences.btCarDeviceName.takeIf { it.isNotBlank() }
                  ?: preferences.btCarDeviceAddress.takeIf { it.isNotBlank() }
                  ?: strings.btTriggerNoDeviceSelected,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        SectionHeader(
          title = strings.settingsDataPrivacySection,
          icon = Icons.Default.PrivacyTip,
        )
        CarCareSurfaceCard {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.docVaultLockSettingLabel,
              style = MaterialTheme.typography.bodyMedium,
              modifier = Modifier.weight(1f).padding(end = 12.dp),
            )
            Switch(
              checked = preferences.vaultLockEnabled,
              onCheckedChange = onToggleVaultLock,
              modifier = Modifier.testTag("settings_vault_lock_switch"),
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.reminderNotifSettingLabel,
              style = MaterialTheme.typography.bodyMedium,
              modifier = Modifier.weight(1f).padding(end = 12.dp),
            )
            Switch(
              checked = preferences.notificationsEnabled,
              onCheckedChange = { enable ->
                if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                  val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS,
                  ) == PackageManager.PERMISSION_GRANTED
                  if (granted) {
                    onToggleNotifications(true)
                  } else {
                    permissionDisclosure.request(PermissionPurpose.NOTIFICATIONS, Manifest.permission.POST_NOTIFICATIONS) { notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) }
                  }
                } else {
                  onToggleNotifications(enable)
                }
              },
              modifier = Modifier.testTag("settings_notifications_switch"),
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .clickable(onClick = onOpenBackup)
              .padding(vertical = 10.dp)
              .testTag("settings_backup"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.backupTitle,
              style = MaterialTheme.typography.bodyMedium,
            )
            Icon(
              imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .clickable(onClick = onOpenAboutPrivacy)
              .padding(vertical = 10.dp)
              .testTag("settings_about_privacy"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.settingsAboutPrivacy,
              style = MaterialTheme.typography.bodyMedium,
            )
            Icon(
              imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .clickable(onClick = onOpenOnboarding)
              .padding(vertical = 10.dp)
              .testTag("settings_reopen_onboarding"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.settingsReopenOnboarding,
              style = MaterialTheme.typography.bodyMedium,
            )
            Icon(
              imageVector = Icons.Default.RestartAlt,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}
