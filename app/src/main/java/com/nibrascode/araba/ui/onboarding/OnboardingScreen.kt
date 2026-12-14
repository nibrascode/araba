package com.nibrascode.araba.ui.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nibrascode.araba.R
import com.nibrascode.araba.core.designsystem.CarCareSurfaceCard
import com.nibrascode.araba.core.designsystem.CompactPickerRow
import com.nibrascode.araba.core.designsystem.PickerOption
import com.nibrascode.araba.core.i18n.LocalAppStrings
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.CountryRegion
import com.nibrascode.araba.core.model.CurrencyCode
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.NumeralStyle
import com.nibrascode.araba.core.model.UserPreferences

@Composable
fun OnboardingScreen(
  preferences: UserPreferences,
  onSelectLanguage: (AppLanguage) -> Unit,
  onSelectCountry: (CountryRegion) -> Unit,
  @Suppress("UNUSED_PARAMETER") onSelectDistanceUnit: (DistanceUnit) -> Unit = {},
  @Suppress("UNUSED_PARAMETER") onSelectNumeralStyle: (NumeralStyle) -> Unit = {},
  @Suppress("UNUSED_PARAMETER") onSelectCurrency: (CurrencyCode) -> Unit = {},
  onCompleteOnboarding: () -> Unit,
) {
  val strings = LocalAppStrings.current

  val languageOptions = AppLanguage.entries.map { lang ->
    PickerOption(
      value = lang,
      label = lang.nativeName,
      subtitle = if (!lang.englishName.equals(lang.nativeName, ignoreCase = true)) lang.englishName else null,
      testTag = "lang_option_${lang.code}",
    )
  }
  val countryOptions = CountryRegion.entries.map { region ->
    PickerOption(
      value = region,
      label = strings.countryLabel(region),
      subtitle = region.defaultLanguage.nativeName,
      testTag = "country_option_${region.code}",
    )
  }

  Scaffold(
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
          .widthIn(max = 600.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(MaterialTheme.shapes.large),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_onboarding_hero_neutral),
            contentDescription = strings.onboardingHeroContentDesc,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
          )
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.78f)),
                ),
              ),
          )
          Column(
            modifier = Modifier
              .align(Alignment.BottomStart)
              .padding(16.dp),
          ) {
            Text(
              text = strings.appName,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = strings.onboardingTitle,
              style = MaterialTheme.typography.titleLarge,
              color = Color.White,
            )
          }
        }

        Text(
          text = strings.onboardingSubtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        CarCareSurfaceCard {
          CompactPickerRow(
            label = strings.onboardingSelectLanguage,
            selectedValueText = preferences.language.nativeName,
            options = languageOptions,
            selectedValue = preferences.language,
            onSelect = onSelectLanguage,
            icon = Icons.Default.Language,
            rowTestTag = "onboarding_language_selector",
            searchable = true,
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CompactPickerRow(
            label = strings.onboardingSelectCountry,
            selectedValueText = strings.countryLabel(preferences.countryRegion),
            options = countryOptions,
            selectedValue = preferences.countryRegion,
            onSelect = onSelectCountry,
            icon = Icons.Default.Public,
            rowTestTag = "onboarding_country_selector",
            searchable = true,
          )
        }

        CarCareSurfaceCard(elevated = true) {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OnboardingHighlightRow(
              icon = Icons.Default.Lock,
              title = strings.onboardingHighlightOfflineTitle,
              description = strings.onboardingHighlightOfflineDesc,
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            OnboardingHighlightRow(
              icon = Icons.Default.Public,
              title = strings.onboardingHighlightGlobalTitle,
              description = strings.onboardingHighlightGlobalDesc,
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            OnboardingHighlightRow(
              icon = Icons.Default.VerifiedUser,
              title = strings.onboardingHighlightPrivacyTitle,
              description = strings.onboardingHighlightPrivacyDesc,
            )
          }
        }

        Button(
          onClick = onCompleteOnboarding,
          modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("onboarding_get_started"),
          contentPadding = PaddingValues(vertical = 15.dp),
        ) {
          Text(
            text = strings.onboardingGetStarted,
            style = MaterialTheme.typography.titleMedium,
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
      }
    }
  }
}

@Composable
private fun OnboardingHighlightRow(
  icon: ImageVector,
  title: String,
  description: String,
) {
  Row(
    horizontalArrangement = Arrangement.spacedBy(12.dp),
    verticalAlignment = Alignment.Top,
  ) {
    Surface(
      shape = RoundedCornerShape(10.dp),
      color = MaterialTheme.colorScheme.primaryContainer,
      modifier = Modifier.size(34.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier.size(18.dp),
        )
      }
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = description,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
