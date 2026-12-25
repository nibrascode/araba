package com.nibrascode.araba.ui.guide

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.StatusPill
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.data.catalog.AtlasRiskLevel
import com.nibrascode.araba.data.catalog.AtlasYearVerdict
import com.nibrascode.araba.data.catalog.ModelReliabilityAtlas
import com.nibrascode.araba.data.catalog.ModelReliabilityAtlasEntry
import com.nibrascode.araba.ui.theme.MonoFontFamily

internal fun reliabilityAtlasTabTitle(lang: AppLanguage): String = when (lang) {
  AppLanguage.AZERBAIJANI -> "Etibarlılıq Atlası"
  AppLanguage.TURKISH -> "Güvenilirlik Atlası"
  AppLanguage.RUSSIAN -> "Атлас надёжности"
  AppLanguage.ARABIC -> "أطلس الموثوقية"
  else -> "Reliability Atlas"
}

private fun allLabel(lang: AppLanguage): String = when (lang) {
  AppLanguage.AZERBAIJANI -> "Hamısı"
  AppLanguage.TURKISH -> "Tümü"
  AppLanguage.RUSSIAN -> "Все"
  AppLanguage.ARABIC -> "الكل"
  else -> "All"
}

private fun riskColor(risk: AtlasRiskLevel): Color = when (risk) {
  AtlasRiskLevel.LOW -> Color(0xFF2E7D32)
  AtlasRiskLevel.MODERATE -> Color(0xFFE65100)
  AtlasRiskLevel.HIGH -> Color(0xFFD84315)
  AtlasRiskLevel.CRITICAL -> Color(0xFFC62828)
}

@Composable
internal fun ReliabilityAtlasFilterBar(
  selectedRegion: String?,
  onSelectRegion: (String?) -> Unit,
  selectedRisk: AtlasRiskLevel?,
  onSelectRisk: (AtlasRiskLevel?) -> Unit,
  resultCount: Int,
  lang: AppLanguage,
) {
  Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      item {
        FilterChip(
          selected = selectedRegion == null,
          onClick = { onSelectRegion(null) },
          label = { Text("${allLabel(lang)} ($resultCount)") },
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("reliability_region_all"),
        )
      }
      items(ModelReliabilityAtlas.regions) { region ->
        FilterChip(
          selected = selectedRegion == region,
          onClick = { onSelectRegion(if (selectedRegion == region) null else region) },
          label = { Text(ModelReliabilityAtlas.regionLabel(region, lang)) },
          modifier = Modifier.minimumInteractiveComponentSize(),
        )
      }
    }

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.padding(bottom = 8.dp),
    ) {
      item {
        FilterChip(
          selected = selectedRisk == null,
          onClick = { onSelectRisk(null) },
          label = { Text(allLabel(lang)) },
          modifier = Modifier.minimumInteractiveComponentSize(),
        )
      }
      items(AtlasRiskLevel.entries) { risk ->
        FilterChip(
          selected = selectedRisk == risk,
          onClick = { onSelectRisk(if (selectedRisk == risk) null else risk) },
          label = { Text(ModelReliabilityAtlas.riskLabel(risk, lang).replaceFirstChar { it.uppercase() }) },
          modifier = Modifier.minimumInteractiveComponentSize(),
        )
      }
    }
  }
}

@Composable
internal fun ReliabilityAtlasEntryCard(
  entry: ModelReliabilityAtlasEntry,
  highlightYear: Int?,
  lang: AppLanguage,
) {
  var expanded by rememberSaveable(entry.make, entry.model, entry.generation) { mutableStateOf(false) }
  val isAz = lang == AppLanguage.AZERBAIJANI
  val riskTint = riskColor(entry.risk)
  val verdict = highlightYear?.takeIf { it in entry.years }?.let {
    ModelReliabilityAtlas.yearVerdict(entry, it)
  }

  CarCareSurfaceCard(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { expanded = !expanded },
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
          Text(
            text = "${entry.make} ${entry.model}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "${entry.generation} • ${entry.years.first}–${entry.years.last}",
            style = MaterialTheme.typography.bodySmall,
            fontFamily = MonoFontFamily,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          StatusPill(
            text = ModelReliabilityAtlas.riskLabel(entry.risk, lang).replaceFirstChar { it.uppercase() },
            containerColor = riskTint.copy(alpha = 0.16f),
            contentColor = riskTint,
          )
          Icon(
            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      if (verdict != null && highlightYear != null) {
        val (verdictText, verdictColor) = when (verdict) {
          AtlasYearVerdict.RECOMMENDED -> (if (isAz) "$highlightYear: Tövsiyə olunan il" else "$highlightYear: Recommended year") to Color(0xFF2E7D32)
          AtlasYearVerdict.AVOID -> (if (isAz) "$highlightYear: Qaçınılmalı il" else "$highlightYear: Year to avoid") to Color(0xFFC62828)
          AtlasYearVerdict.NEUTRAL -> (if (isAz) "$highlightYear: Orta / yoxlanılmalı" else "$highlightYear: Neutral — inspect carefully") to Color(0xFFE65100)
        }
        Surface(
          color = verdictColor.copy(alpha = 0.14f),
          shape = MaterialTheme.shapes.small,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = if (verdict == AtlasYearVerdict.RECOMMENDED) Icons.Default.CheckCircle else Icons.Default.ReportProblem,
              contentDescription = null,
              tint = verdictColor,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = verdictText,
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.SemiBold,
              color = verdictColor,
            )
          }
        }
      }

      // Quick summary rows always visible
      AtlasKeyValueRow(
        label = if (isAz) "Tövsiyə olunan illər" else "Recommended years",
        value = if (isAz) entry.recommendedYears else ModelReliabilityAtlas.neutralText(entry.recommendedYears, lang),
        accent = Color(0xFF2E7D32),
      )
      AtlasKeyValueRow(
        label = if (isAz) "Qaçınılmalı illər" else "Years to avoid",
        value = if (isAz) entry.avoidYears else ModelReliabilityAtlas.neutralText(entry.avoidYears, lang),
        accent = Color(0xFFC62828),
      )

      AnimatedVisibility(visible = expanded) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          HorizontalDivider(modifier = Modifier.padding(vertical = 2.dp))

          AtlasDetailBlock(
            icon = Icons.Default.DirectionsCar,
            title = if (isAz) "Ötürücü və Mühərrik" else "Drivetrain & Engine",
            body = "${entry.drivetrain} • ${entry.engineLayout}",
          )
          AtlasDetailBlock(
            icon = Icons.Default.ReportProblem,
            title = if (isAz) "Riskli aqreqatlar" else "Risky units",
            body = if (isAz) entry.riskyUnits else ModelReliabilityAtlas.neutralText(entry.riskyUnits, lang),
          )
          AtlasDetailBlock(
            icon = Icons.Default.Info,
            title = if (isAz) "Buraxılışlara görə sorunlar" else "Known issues",
            body = entry.knownIssues,
          )
          AtlasDetailBlock(
            icon = Icons.Default.ReportProblem,
            title = if (isAz) "Zəif nöqtələr" else "Weak points",
            body = entry.weakPoints,
          )
          AtlasDetailBlock(
            icon = Icons.Default.Info,
            title = if (isAz) "Nəsil və bazar fərqləri" else "Generation & market differences",
            body = entry.marketDifferences,
          )
          AtlasDetailBlock(
            icon = Icons.Default.Build,
            title = if (isAz) "Həll yolları" else "Solutions & prevention",
            body = entry.solutions,
          )
          AtlasDetailBlock(
            icon = Icons.Default.VerifiedUser,
            title = if (isAz) "Alarkən diqqət edilməli məqamlar" else "Pre-purchase checks",
            body = entry.buyingChecks,
          )
        }
      }
    }
  }
}

@Composable
private fun AtlasKeyValueRow(label: String, value: String, accent: Color) {
  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.SemiBold,
      color = accent,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Composable
private fun AtlasDetailBlock(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  title: String,
  body: String,
) {
  Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(16.dp),
      )
      Text(
        text = title,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
      )
    }
    Text(
      text = body,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
