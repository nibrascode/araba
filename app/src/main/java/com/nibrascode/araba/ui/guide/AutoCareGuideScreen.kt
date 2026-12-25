package com.nibrascode.araba.ui.guide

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BuildCircle
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.OilBarrel
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Troubleshoot
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nibrascode.araba.R
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CarCareTopBar
import com.nibrascode.araba.core.designsystem.LiveDashboardLightLens
import com.nibrascode.araba.core.designsystem.RealDashboardClusterHeroBanner
import com.nibrascode.araba.core.designsystem.RealPhotoDiagnosticBanner
import com.nibrascode.araba.core.designsystem.StatusPill
import com.nibrascode.araba.core.designsystem.VisualDiagnosticComparisonCard
import com.nibrascode.araba.core.i18n.AppStrings
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.DashboardWarningLight
import com.nibrascode.araba.core.model.UserPreferences
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.WarningSeverity
import com.nibrascode.araba.data.calculator.AutoCareOilAndAttentionCatalog
import com.nibrascode.araba.data.calculator.CarAttentionGuideEntry
import com.nibrascode.araba.data.calculator.OemPartsCatalog
import com.nibrascode.araba.data.calculator.OemPartsReference
import com.nibrascode.araba.data.calculator.OilChangeGuideEntry
import com.nibrascode.araba.data.calculator.SymptomCategory
import com.nibrascode.araba.data.calculator.SymptomDiagnosisCatalog
import com.nibrascode.araba.data.calculator.SymptomDiagnosisEntry
import com.nibrascode.araba.data.calculator.SymptomUrgency
import com.nibrascode.araba.data.calculator.VisualAtlasCategory
import com.nibrascode.araba.data.calculator.VisualDiagnosticsAtlasCatalog
import com.nibrascode.araba.data.catalog.AtlasRiskLevel
import com.nibrascode.araba.data.catalog.ModelReliabilityAtlas
import com.nibrascode.araba.data.catalog.RoadsideCatalog
import com.nibrascode.araba.ui.theme.MonoFontFamily
import com.nibrascode.araba.ui.theme.semanticColors
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AutoCareGuideScreen(
  preferences: UserPreferences,
  initialTab: Int = 0,
  onNavigateBack: () -> Unit,
  onOpenCameraLightScanner: () -> Unit = {},
  onOpenDamageScanner: () -> Unit = {},
  viewModel: AutoCareGuideViewModel = hiltViewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val strings = LocalAppStrings.current
  val lang = preferences.language

  var selectedTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 6)) }
  var selectedReliabilityRegion by rememberSaveable { mutableStateOf<String?>(null) }
  var selectedReliabilityRisk by rememberSaveable { mutableStateOf<AtlasRiskLevel?>(null) }
  var searchQuery by rememberSaveable { mutableStateOf("") }
  var selectedSymptomCat by rememberSaveable { mutableStateOf(SymptomCategory.ALL) }
  var selectedAtlasCat by rememberSaveable { mutableStateOf(VisualAtlasCategory.ALL) }
  var atlasCriticalOnly by rememberSaveable { mutableStateOf(false) }
  var selectedLightId by rememberSaveable { mutableStateOf(RoadsideCatalog.warningLights.first().id) }
  val listState = rememberLazyListState()
  val scope = rememberCoroutineScope()

  val attentionEntries = remember { AutoCareOilAndAttentionCatalog.carAttentionGuides() }
  val oilEntries = remember { AutoCareOilAndAttentionCatalog.oilChangeIntervals() }
  val symptomEntries = remember { SymptomDiagnosisCatalog.allSymptoms() }
  val atlasEntries = remember { VisualDiagnosticsAtlasCatalog.allEntries() }
  val oemEntries = remember { OemPartsCatalog.allEntries() }

  val q = searchQuery.trim().lowercase()

  val reliabilityYearHint = remember(searchQuery, uiState.selectedVehicle) {
    ModelReliabilityAtlas.extractYearFromQuery(searchQuery) ?: uiState.selectedVehicle?.modelYear
  }
  val filteredReliability = remember(searchQuery, selectedReliabilityRegion, selectedReliabilityRisk) {
    ModelReliabilityAtlas.search(
      query = searchQuery,
      region = selectedReliabilityRegion,
      risk = selectedReliabilityRisk,
    )
  }

  val filteredOem = remember(oemEntries, q) {
    if (q.isBlank()) oemEntries
    else oemEntries.filter { entry ->
      entry.platformTitle.lowercase().contains(q) ||
        entry.coveredModels.lowercase().contains(q) ||
        entry.oilFilterCode.lowercase().contains(q) ||
        entry.airFilterCode.lowercase().contains(q) ||
        entry.sparkPlugSpec.lowercase().contains(q) ||
        entry.batterySpec.lowercase().contains(q)
    }
  }

  val filteredAtlas = remember(atlasEntries, selectedAtlasCat, atlasCriticalOnly, q, lang) {
    atlasEntries.filter { entry ->
      val catOk = selectedAtlasCat == VisualAtlasCategory.ALL || entry.category == selectedAtlasCat
      val critOk = !atlasCriticalOnly || entry.isCritical
      val queryOk = q.isBlank() ||
        entry.title.resolve(lang).lowercase().contains(q) ||
        entry.whatYouSee.resolve(lang).lowercase().contains(q) ||
        entry.rootCause.resolve(lang).lowercase().contains(q) ||
        entry.actionToTake.resolve(lang).lowercase().contains(q)
      catOk && critOk && queryOk
    }
  }

  val filteredLights = remember(q, strings) {
    if (q.isBlank()) RoadsideCatalog.warningLights
    else RoadsideCatalog.warningLights.filter { light ->
      light.codeLabel.lowercase().contains(q) ||
        strings.warningLightTitle(light.id).lowercase().contains(q) ||
        strings.warningLightDesc(light.id).lowercase().contains(q) ||
        strings.warningLightAction(light.id).lowercase().contains(q)
    }
  }

  val filteredAttention = remember(attentionEntries, q, lang) {
    if (q.isBlank()) attentionEntries
    else attentionEntries.filter { entry ->
      entry.title.resolve(lang).lowercase().contains(q) ||
        entry.modelsCovered.resolve(lang).lowercase().contains(q) ||
        entry.criticalChecks.any { it.resolve(lang).lowercase().contains(q) } ||
        entry.buyerWarning.resolve(lang).lowercase().contains(q)
    }
  }

  val filteredOil = remember(oilEntries, q, lang) {
    if (q.isBlank()) oilEntries
    else oilEntries.filter { entry ->
      entry.title.resolve(lang).lowercase().contains(q) ||
        entry.coveredCars.resolve(lang).lowercase().contains(q) ||
        entry.engineIntervalKm.resolve(lang).lowercase().contains(q) ||
        entry.gearboxIntervalKm.resolve(lang).lowercase().contains(q) ||
        entry.recommendedSpec.resolve(lang).lowercase().contains(q)
    }
  }

  val filteredSymptoms = remember(symptomEntries, selectedSymptomCat, q, lang) {
    symptomEntries.filter { entry ->
      val catOk = selectedSymptomCat == SymptomCategory.ALL || entry.category == selectedSymptomCat
      val queryOk = q.isBlank() ||
        entry.symptomTitle.resolve(lang).lowercase().contains(q) ||
        entry.meaningAndCauses.resolve(lang).lowercase().contains(q) ||
        entry.actionToTake.resolve(lang).lowercase().contains(q)
      catOk && queryOk
    }
  }

  Scaffold(
    topBar = {
      CarCareTopBar(
        title = strings.guideTitle,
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
      Column(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxSize(),
      ) {
        PrimaryScrollableTabRow(
          selectedTabIndex = selectedTab,
          edgePadding = 12.dp,
        ) {
          Tab(
            selected = selectedTab == 0,
            onClick = { selectedTab = 0 },
            text = { Text(strings.guideTabAttention, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_attention"),
          )
          Tab(
            selected = selectedTab == 1,
            onClick = { selectedTab = 1 },
            text = { Text(strings.guideTabOilIntervals, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_oil"),
          )
          Tab(
            selected = selectedTab == 2,
            onClick = { selectedTab = 2 },
            text = { Text(strings.guideTabSymptoms, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_symptoms"),
          )
          Tab(
            selected = selectedTab == 3,
            onClick = { selectedTab = 3 },
            text = { Text(strings.sosTabLights, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_lights"),
          )
          Tab(
            selected = selectedTab == 4,
            onClick = { selectedTab = 4 },
            text = { Text(strings.guideTabVisualAtlas, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_visual_atlas"),
          )
          Tab(
            selected = selectedTab == 5,
            onClick = { selectedTab = 5 },
            text = { Text(strings.guideTabOemParts, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_oem_parts"),
          )
          Tab(
            selected = selectedTab == 6,
            onClick = { selectedTab = 6 },
            text = { Text(reliabilityAtlasTabTitle(lang), maxLines = 1, overflow = TextOverflow.Ellipsis) },
            modifier = Modifier.testTag("guide_tab_reliability_atlas"),
          )
        }

        OutlinedTextField(
          value = searchQuery,
          onValueChange = { searchQuery = it },
          placeholder = { Text(strings.guideSearchHint, maxLines = 1, overflow = TextOverflow.Ellipsis) },
          leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(
                onClick = { searchQuery = "" },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(Icons.Default.Clear, contentDescription = strings.cancel)
              }
            }
          },
          singleLine = true,
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .testTag("guide_search_input"),
        )

        if (selectedTab == 2) {
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 8.dp),
          ) {
            items(SymptomCategory.entries) { cat ->
              FilterChip(
                selected = selectedSymptomCat == cat,
                onClick = { selectedSymptomCat = cat },
                label = { Text(symptomCategoryLabel(cat, strings)) },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("symptom_cat_${cat.key}"),
              )
            }
          }
        } else if (selectedTab == 4) {
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 8.dp),
          ) {
            item {
              FilterChip(
                selected = atlasCriticalOnly,
                onClick = { atlasCriticalOnly = !atlasCriticalOnly },
                leadingIcon = { Icon(Icons.Default.Error, contentDescription = null, modifier = Modifier.size(16.dp)) },
                label = { Text(strings.atlasCriticalOnlyFilter) },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("atlas_critical_only_chip"),
              )
            }
            items(VisualAtlasCategory.entries) { cat ->
              FilterChip(
                selected = selectedAtlasCat == cat,
                onClick = { selectedAtlasCat = cat },
                label = { Text(visualAtlasCategoryLabel(cat, strings)) },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("atlas_cat_${cat.key}"),
              )
            }
          }
        }

        if (selectedTab == 6) {
          ReliabilityAtlasFilterBar(
            selectedRegion = selectedReliabilityRegion,
            onSelectRegion = { selectedReliabilityRegion = it },
            selectedRisk = selectedReliabilityRisk,
            onSelectRisk = { selectedReliabilityRisk = it },
            resultCount = filteredReliability.size,
            lang = lang,
          )
        }

        LazyColumn(
          state = listState,
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp, top = 4.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          when (selectedTab) {
            0 -> {
              items(filteredAttention, key = { it.id }) { entry ->
                AttentionGuideCard(entry = entry, lang = preferences.language, strings = strings)
              }
            }
            1 -> {
              item(key = "oil_bay_photo_banner") {
                RealPhotoDiagnosticBanner(
                  drawableResId = R.drawable.img_engine_bay_oil_check_1796492136903,
                  badgeText = strings.guideEngineOilLabel,
                  captionText = strings.guideSubtitle,
                  badgeColor = Color(0xFFFFB300),
                )
              }
              uiState.selectedVehicle?.let { vehicle ->
                item(key = "active_vehicle_oil_spotlight") {
                  ActiveVehicleOilSpotlightCard(
                    vehicle = vehicle,
                    preferences = preferences,
                    strings = strings,
                  )
                }
              }
              items(filteredOil, key = { it.id }) { entry ->
                OilIntervalGuideCard(entry = entry, lang = preferences.language, strings = strings)
              }
            }
            2 -> {
              item(key = "exhaust_smoke_photo_banner") {
                RealPhotoDiagnosticBanner(
                  drawableResId = R.drawable.img_exhaust_diagnostics_1796492140400,
                  badgeText = strings.guideTabSymptoms,
                  captionText = strings.guideSubtitle,
                  badgeColor = Color(0xFF00E5FF),
                )
              }
              items(filteredSymptoms, key = { it.id }) { entry ->
                SymptomGuideCard(entry = entry, lang = preferences.language, strings = strings)
              }
            }
            3 -> {
              item(key = "guide_cluster_hero") {
                RealDashboardClusterHeroBanner(
                  lights = RoadsideCatalog.warningLights,
                  selectedLightId = selectedLightId,
                  onSelectLight = { picked ->
                    selectedLightId = picked.id
                    val idx = filteredLights.indexOfFirst { it.id == picked.id }
                    if (idx >= 0) {
                      scope.launch { listState.animateScrollToItem(idx + 2) }
                    }
                  },
                  title = strings.sosTabLights,
                  subtitle = strings.sosSubtitle,
                )
              }
              item(key = "guide_camera_diagnose_action") {
                Button(
                  onClick = onOpenCameraLightScanner,
                  modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("guide_camera_diagnose_btn"),
                ) {
                  Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(modifier = Modifier.size(8.dp))
                  Text(strings.scannerCameraDiagnoseBtn)
                }
              }
              items(filteredLights, key = { it.id }) { light ->
                WarningLightDetailCard(
                  light = light,
                  strings = strings,
                )
              }
            }
            4 -> {
              val showFluidsHero = selectedAtlasCat == VisualAtlasCategory.SPARK_PLUGS ||
                selectedAtlasCat == VisualAtlasCategory.FLUIDS
              item(key = "atlas_photo_banner") {
                RealPhotoDiagnosticBanner(
                  drawableResId = if (showFluidsHero) {
                    R.drawable.img_fluids_sparkplug_atlas_1796500515948
                  } else {
                    R.drawable.img_tire_brake_atlas_1796500507670
                  },
                  badgeText = strings.guideTabVisualAtlas,
                  captionText = if (showFluidsHero) {
                    "${strings.atlasCatSparkPlugs} • ${strings.atlasCatFluids}"
                  } else {
                    "${strings.atlasCatTires} • ${strings.atlasCatBrakes}"
                  },
                  badgeColor = if (showFluidsHero) Color(0xFFFFB300) else Color(0xFF00E5FF),
                )
              }
              item(key = "atlas_camera_scan_action") {
                Button(
                  onClick = onOpenDamageScanner,
                  modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("atlas_open_damage_scanner_btn"),
                ) {
                  Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(modifier = Modifier.size(8.dp))
                  Text(strings.atlasScanWithCameraBtn)
                }
              }
              items(filteredAtlas, key = { it.id }) { entry ->
                VisualDiagnosticComparisonCard(
                  entry = entry,
                  lang = preferences.language,
                  strings = strings,
                )
              }
            }
            6 -> {
              items(
                items = filteredReliability,
                key = { "${it.make}_${it.model}_${it.generation}_${it.years.first}" },
              ) { entry ->
                ReliabilityAtlasEntryCard(
                  entry = entry,
                  highlightYear = reliabilityYearHint,
                  lang = lang,
                )
              }
            }
            else -> {
              uiState.selectedVehicle?.let { vehicle ->
                val recommendedOem = OemPartsCatalog.recommendForVehicle(vehicle)
                item(key = "active_vehicle_oem_card") {
                  OemPartsReferenceCard(
                    entry = recommendedOem,
                    vehicleLabel = "${vehicle.modelYear} ${vehicle.displayTitle}",
                    strings = strings,
                    isHighlighted = true,
                  )
                }
              }
              item(key = "oem_ai_lookup_action") {
                Button(
                  onClick = { viewModel.lookupOemPartsWithAi(searchQuery) },
                  enabled = !uiState.isLoadingOemAi,
                  modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("guide_oem_ai_btn"),
                ) {
                  if (uiState.isLoadingOemAi) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                  } else {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                  }
                  Spacer(modifier = Modifier.size(8.dp))
                  Text(strings.guideOemAiLookupBtn, maxLines = 1)
                }
              }
              if (uiState.isLoadingOemAi || uiState.oemAiLookupText.isNotBlank() || !uiState.oemAiError.isNullOrBlank()) {
                item(key = "oem_ai_lookup_result") {
                  CarCareSurfaceCard(modifier = Modifier.testTag("guide_oem_ai_result_card")) {
                    if (uiState.isLoadingOemAi && uiState.oemAiLookupText.isBlank()) {
                      Text(strings.aiThinkingLabel, style = MaterialTheme.typography.bodyMedium)
                    } else if (!uiState.oemAiError.isNullOrBlank() && uiState.oemAiLookupText.isBlank()) {
                      Text(uiState.oemAiError.orEmpty(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
                    } else {
                      Text(uiState.oemAiLookupText, style = MaterialTheme.typography.bodyMedium)
                    }
                  }
                }
              }
              items(filteredOem, key = { it.id }) { entry ->
                OemPartsReferenceCard(
                  entry = entry,
                  vehicleLabel = null,
                  strings = strings,
                  isHighlighted = false,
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
private fun ActiveVehicleOilSpotlightCard(
  vehicle: Vehicle,
  preferences: UserPreferences,
  strings: AppStrings,
) {
  val oil = remember(vehicle, preferences.language) {
    AutoCareOilAndAttentionCatalog.recommendForVehicle(vehicle, preferences.language)
  }
  CarCareSurfaceCard(modifier = Modifier.testTag("guide_active_vehicle_oil_card")) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Default.DirectionsCar,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(20.dp),
      )
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = strings.guideMyVehicleOilTitle,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.SemiBold,
        )
        Text(
          text = "${vehicle.modelYear} ${vehicle.displayTitle}",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      }
    }
    Spacer(modifier = Modifier.height(10.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = "${strings.guideEngineOilLabel}: ${oil.engineOilInterval}",
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          fontFamily = MonoFontFamily,
          color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
        Text(
          text = "${strings.guideOilSpecLabel}: ${oil.engineOilSpec}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(
          text = "${strings.guideGearboxOilLabel}: ${oil.gearboxOilInterval}",
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          fontFamily = MonoFontFamily,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = oil.gearboxOilSpec,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = oil.severeConditionNote,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
private fun AttentionGuideCard(
  entry: CarAttentionGuideEntry,
  lang: com.nibrascode.araba.core.model.AppLanguage,
  strings: AppStrings,
) {
  CarCareSurfaceCard {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Default.VerifiedUser,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(20.dp),
      )
      Text(
        text = entry.title.resolve(lang),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = "${strings.guideCoveredModelsLabel}: ${entry.modelsCovered.resolve(lang)}",
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.secondary,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      entry.criticalChecks.forEach { check ->
        Text(
          text = "• ${check.resolve(lang)}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
    }
    Spacer(modifier = Modifier.height(10.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = MaterialTheme.semanticColors.attentionContainer.copy(alpha = 0.7f),
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Text(
          text = strings.guideBuyerTipLabel,
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.semanticColors.onAttentionContainer,
        )
        Text(
          text = entry.buyerWarning.resolve(lang),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.semanticColors.onAttentionContainer,
        )
      }
    }
  }
}

@Composable
private fun OilIntervalGuideCard(
  entry: OilChangeGuideEntry,
  lang: com.nibrascode.araba.core.model.AppLanguage,
  strings: AppStrings,
) {
  CarCareSurfaceCard {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Default.OilBarrel,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(20.dp),
      )
      Text(
        text = entry.title.resolve(lang),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = entry.coveredCars.resolve(lang),
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(modifier = Modifier.height(10.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = strings.guideEngineOilLabel,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
          )
        }
        Text(
          text = entry.engineIntervalKm.resolve(lang),
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.Bold,
          fontFamily = MonoFontFamily,
          color = MaterialTheme.colorScheme.primary,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(
          text = strings.guideGearboxOilLabel,
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.SemiBold,
        )
        Text(
          text = entry.gearboxIntervalKm.resolve(lang),
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          fontFamily = MonoFontFamily,
          color = MaterialTheme.colorScheme.onSurface,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(
          text = "${strings.guideOilSpecLabel}: ${entry.recommendedSpec.resolve(lang)}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSecondaryContainer,
        )
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = "${strings.guideWhyMattersLabel}: ${entry.whyItMatters.resolve(lang)}",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Composable
private fun SymptomGuideCard(
  entry: SymptomDiagnosisEntry,
  lang: com.nibrascode.araba.core.model.AppLanguage,
  strings: AppStrings,
) {
  val (pillBg, pillFg, pillIcon, pillText) = when (entry.urgency) {
    SymptomUrgency.STOP_NOW -> QuadGuideTuple(
      MaterialTheme.semanticColors.overdueContainer,
      MaterialTheme.semanticColors.onOverdueContainer,
      Icons.Default.Error,
      strings.guideUrgencyStop,
    )
    SymptomUrgency.CHECK_SOON -> QuadGuideTuple(
      MaterialTheme.semanticColors.attentionContainer,
      MaterialTheme.semanticColors.onAttentionContainer,
      Icons.Default.Warning,
      strings.guideUrgencySoon,
    )
    SymptomUrgency.MONITOR -> QuadGuideTuple(
      MaterialTheme.semanticColors.healthyContainer,
      MaterialTheme.semanticColors.onHealthyContainer,
      Icons.Default.CheckCircle,
      strings.guideUrgencyMonitor,
    )
  }

  val linkedLightId = linkedDashboardLightId(entry.id)
  val linkedSeverity = when (entry.urgency) {
    SymptomUrgency.STOP_NOW -> WarningSeverity.CRITICAL_STOP
    SymptomUrgency.CHECK_SOON -> WarningSeverity.CAUTION_SERVICE
    SymptomUrgency.MONITOR -> WarningSeverity.INFO_ADVISORY
  }

  CarCareSurfaceCard {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalAlignment = Alignment.Top,
    ) {
      LiveDashboardLightLens(
        lightId = linkedLightId,
        severity = linkedSeverity,
        flashing = entry.urgency == SymptomUrgency.STOP_NOW,
        size = 50.dp,
      )
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = entry.symptomTitle.resolve(lang),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(6.dp))
        StatusPill(
          text = pillText,
          containerColor = pillBg,
          contentColor = pillFg,
          icon = pillIcon,
        )
      }
    }

    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = strings.guideMeaningLabel,
      style = MaterialTheme.typography.labelMedium,
      fontWeight = FontWeight.SemiBold,
      color = MaterialTheme.colorScheme.primary,
    )
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = entry.meaningAndCauses.resolve(lang),
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurface,
    )

    Spacer(modifier = Modifier.height(8.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Text(
          text = strings.guideActionLabel,
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = entry.actionToTake.resolve(lang),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
    }
  }
}

private fun symptomCategoryLabel(category: SymptomCategory, strings: AppStrings): String = when (category) {
  SymptomCategory.ALL -> strings.guideCatAll
  SymptomCategory.ENGINE -> strings.guideCatEngine
  SymptomCategory.SMOKE -> strings.guideCatSmoke
  SymptomCategory.TRANSMISSION -> strings.guideCatTrans
  SymptomCategory.SUSPENSION -> strings.guideCatSuspension
  SymptomCategory.BRAKES -> strings.guideCatBrakes
  SymptomCategory.COOLING -> strings.guideCatCooling
  SymptomCategory.ELECTRICAL -> strings.guideCatElectrical
}

private fun visualAtlasCategoryLabel(category: VisualAtlasCategory, strings: AppStrings): String = when (category) {
  VisualAtlasCategory.ALL -> strings.guideCatAll
  VisualAtlasCategory.TIRES -> strings.atlasCatTires
  VisualAtlasCategory.BRAKES -> strings.atlasCatBrakes
  VisualAtlasCategory.SPARK_PLUGS -> strings.atlasCatSparkPlugs
  VisualAtlasCategory.FLUIDS -> strings.atlasCatFluids
}

private fun linkedDashboardLightId(symptomId: String): String = when (symptomId) {
  "sym_white_smoke", "sym_overheat_idle", "sym_sweet_cabin_fog" -> "coolant_temp"
  "sym_blue_smoke", "sym_cold_rattle", "sym_rod_knock", "sym_lifter_tick", "sym_oil_mayo", "sym_burning_oil_smell" -> "oil_pressure"
  "sym_black_smoke", "sym_check_engine_flash", "sym_rotten_egg" -> "check_engine"
  "sym_battery_light_drive", "sym_ev_iccu_fan" -> "battery"
  "sym_weak_12v_christmas" -> "abs"
  "sym_brake_shudder" -> "brake_system"
  "sym_speed_vibe", "sym_wheel_bearing_hum", "sym_front_clunk" -> "esc"
  "sym_at_jerk", "sym_at_shudder", "sym_cvt_whine" -> "epc"
  else -> "check_engine"
}

@Composable
private fun WarningLightDetailCard(
  light: DashboardWarningLight,
  strings: AppStrings,
) {
  val (containerColor, contentColor) = when (light.severity) {
    WarningSeverity.CRITICAL_STOP ->
      MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
    WarningSeverity.CAUTION_SERVICE ->
      MaterialTheme.semanticColors.attentionContainer to MaterialTheme.semanticColors.onAttentionContainer
    WarningSeverity.INFO_ADVISORY ->
      MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
  }
  CarCareSurfaceCard(modifier = Modifier.testTag("guide_light_card_${light.id}")) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      LiveDashboardLightLens(
        lightId = light.id,
        severity = light.severity,
        flashing = true,
        size = 58.dp,
      )
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = strings.warningLightTitle(light.id),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(4.dp))
        StatusPill(
          text = strings.warningSeverityLabel(light.severity),
          containerColor = containerColor,
          contentColor = contentColor,
        )
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = strings.warningLightDesc(light.id),
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    ) {
      Text(
        text = "${strings.sosActionPrefix}: ${strings.warningLightAction(light.id)}",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
          .fillMaxWidth()
          .padding(10.dp),
      )
    }
  }
}

private data class QuadGuideTuple<A, B, C, D>(
  val first: A,
  val second: B,
  val third: C,
  val fourth: D,
)

@Composable
private fun OemPartsReferenceCard(
  entry: OemPartsReference,
  vehicleLabel: String?,
  strings: AppStrings,
  isHighlighted: Boolean,
) {
  CarCareSurfaceCard(modifier = if (isHighlighted) Modifier.testTag("guide_active_oem_card") else Modifier) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Default.Handyman,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(20.dp),
      )
      Column(modifier = Modifier.weight(1f)) {
        if (vehicleLabel != null) {
          Text(
            text = vehicleLabel,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
          )
        }
        Text(
          text = entry.platformTitle,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
      }
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = entry.coveredModels,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Surface(
      shape = MaterialTheme.shapes.small,
      color = if (isHighlighted) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
      } else {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
      },
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp),
      ) {
        OemSpecRow(label = strings.guideOemOilFilterLabel, value = entry.oilFilterCode)
        OemSpecRow(label = strings.guideOemAirFilterLabel, value = entry.airFilterCode)
        OemSpecRow(label = strings.guideOemCabinFilterLabel, value = entry.cabinFilterCode)
        OemSpecRow(label = strings.guideOemSparkPlugLabel, value = entry.sparkPlugSpec)
        OemSpecRow(label = strings.guideOemBatteryLabel, value = entry.batterySpec)
        OemSpecRow(label = strings.guideOemWiperLabel, value = entry.wiperSizes)
      }
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = entry.coolantAndBrakeFluidNote,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.secondary,
    )
  }
}

@Composable
private fun OemSpecRow(
  label: String,
  value: String,
) {
  Column {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.SemiBold,
      color = MaterialTheme.colorScheme.primary,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall,
      fontFamily = MonoFontFamily,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

