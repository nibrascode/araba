package com.nibrascode.araba.ui.privacy

import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nibrascode.araba.core.i18n.PRIVACY_POLICY_URL
import com.nibrascode.araba.core.model.AppLanguage

enum class ConsentLanguage(val tag: String, val label: String) {
  EN("en", "English"),
  AZ("az", "Azərbaycan"),
  ZH("zh-CN", "简体中文");

  companion object {
    fun fromDeviceOrPref(prefLang: AppLanguage): ConsentLanguage {
      val sysLang = runCatching {
        val locales = Resources.getSystem().configuration.locales
        if (locales.size() > 0) locales[0].language else "en"
      }.getOrDefault("en")
      return when {
        sysLang == "zh" -> ZH
        sysLang == "az" || prefLang == AppLanguage.AZERBAIJANI -> AZ
        else -> EN
      }
    }
  }
}

private data class ConsentCopy(
  val title: String,
  val subtitle: String,
  val sectionLocalTitle: String,
  val sectionLocalBody: String,
  val sectionPermsTitle: String,
  val sectionPermsBody: String,
  val sectionOptionalTitle: String,
  val sectionOptionalBody: String,
  val sectionRightsTitle: String,
  val sectionRightsBody: String,
  val readFullPolicy: String,
  val agreeButton: String,
  val disagreeButton: String,
)

private fun copyFor(lang: ConsentLanguage): ConsentCopy = when (lang) {
  ConsentLanguage.AZ -> ConsentCopy(
    title = "Məxfilik Bildirişi və Razılıq",
    subtitle = "Nibras Araba tətbiqindən istifadə etməzdən əvvəl məlumatların necə işləndiyi ilə tanış olun.",
    sectionLocalTitle = "1. Məlumatlar cihazınızda saxlanılır",
    sectionLocalBody = "Avtomobillər, servis, yanacaq, xərc, sənəd, təkər, səfər və yoxlama qeydləri cihazınızda yerli bazada saxlanılır. Məxfilik siyasəti: $PRIVACY_POLICY_URL",
    sectionPermsTitle = "2. Könüllü icazələr",
    sectionPermsBody = "Məkan (səfər və park yeri), mikrofon (mühərrik səsi yoxlaması — yalnız cihazda analiz olunur), Bluetooth (OBD-II adapteri) və bildirişlər (xatırlatmalar) yalnız həmin funksiyanı açdığınız anda istənilir. Arxa fonda məkan toplanmır.",
    sectionOptionalTitle = "3. Könüllü onlayn funksiyalar",
    sectionOptionalBody = "Bulud sinxronizasiyası, paylaşılan qaraj və süni intellekt köməkçisi yalnız özünüz aktivləşdirdikdə işləyir. Əks halda tətbiq tam oflayn işləyir və reklam SDK-sı yoxdur.",
    sectionRightsTitle = "4. Sizin hüquqlarınız",
    sectionRightsBody = "İstənilən vaxt Ayarlar → Məxfilik bölməsindən bütün məlumatları ixrac edə və ya silə bilərsiniz. Razılaşmasanız tətbiq bağlanacaq. Əlaqə: nibrascode@gmail.com",
    readFullPolicy = "Tam məxfilik siyasətini aç",
    agreeButton = "Razıyam və davam et",
    disagreeButton = "Razı deyiləm (Çıx)",
  )
  ConsentLanguage.ZH -> ConsentCopy(
    title = "隐私声明与用户同意",
    subtitle = "在开始使用 Nibras Araba 之前，请阅读以下隐私保护摘要。",
    sectionLocalTitle = "1. 本地优先存储",
    sectionLocalBody = "您的车辆信息、保养、加油、费用、证件、轮胎、行程及购车检查记录默认保存在您的设备本地。完整隐私政策：$PRIVACY_POLICY_URL",
    sectionPermsTitle = "2. 按需申请的可选权限",
    sectionPermsBody = "定位（仅用于行程记录和停车位置，绝不后台定位）、麦克风（发动机声音检测，仅在设备本地分析且不上传录音）、蓝牙（连接 OBD-II 适配器）和通知（保养与证件到期提醒）均仅在您主动使用相应功能时请求。",
    sectionOptionalTitle = "3. 可选在线功能与无广告",
    sectionOptionalBody = "云同步、共享车库与 AI 助手均为可选功能，仅在您主动开启并使用时传输必要数据。本应用不包含任何第三方广告 SDK，不出售您的个人数据。",
    sectionRightsTitle = "4. 您的权利",
    sectionRightsBody = "您可随时在“设置 → 隐私”中导出或删除所有数据。如您不同意本隐私政策，可点击下方按钮退出应用。联系邮箱：nibrascode@gmail.com",
    readFullPolicy = "查看完整隐私政策",
    agreeButton = "同意并继续",
    disagreeButton = "不同意并退出",
  )
  ConsentLanguage.EN -> ConsentCopy(
    title = "Privacy Notice & Consent",
    subtitle = "Please review how Nibras Araba handles your data before continuing.",
    sectionLocalTitle = "1. Local-first storage",
    sectionLocalBody = "Your vehicles, maintenance, fuel, expense, document, tire, trip, and inspection records are stored locally on your device. Full policy: $PRIVACY_POLICY_URL",
    sectionPermsTitle = "2. Optional permissions",
    sectionPermsBody = "Location (trips and parking spot — never collected in the background), Microphone (on-device engine sound check — audio is never uploaded), Bluetooth (OBD-II adapter), and Notifications (service reminders) are requested only when you use those features.",
    sectionOptionalTitle = "3. Optional online features & no ads",
    sectionOptionalBody = "Cloud sync, shared garage, and AI assistance are optional and only active if you choose to use them. The app works offline, contains no ad SDKs, and never sells your data.",
    sectionRightsTitle = "4. Your rights",
    sectionRightsBody = "You can export or delete all data anytime under Settings → Privacy. If you disagree, the app will close. Contact: nibrascode@gmail.com",
    readFullPolicy = "Read full privacy policy",
    agreeButton = "Agree & Continue",
    disagreeButton = "Disagree & Exit",
  )
}

@Composable
fun PrivacyConsentScreen(
  initialLanguage: AppLanguage,
  onAccept: () -> Unit,
  onDecline: () -> Unit,
) {
  val context = LocalContext.current
  var selectedLang by rememberSaveable {
    mutableStateOf(ConsentLanguage.fromDeviceOrPref(initialLanguage))
  }
  val copy = copyFor(selectedLang)

  Scaffold { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .padding(horizontal = 20.dp, vertical = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier = Modifier
          .widthIn(max = 640.dp)
          .weight(1f)
          .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          ConsentLanguage.entries.forEach { lang ->
            FilterChip(
              selected = selectedLang == lang,
              onClick = { selectedLang = lang },
              label = { Text(lang.label) },
              modifier = Modifier.testTag("consent_lang_${lang.name.lowercase()}"),
            )
          }
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = MaterialTheme.shapes.medium,
          ) {
            Icon(
              imageVector = Icons.Default.Shield,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier
                .padding(10.dp)
                .size(28.dp),
            )
          }
          Column {
            Text(
              text = copy.title,
              style = MaterialTheme.typography.headlineSmall,
              fontWeight = FontWeight.Bold,
            )
            Text(
              text = copy.subtitle,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        HorizontalDivider()

        ConsentSection(copy.sectionLocalTitle, copy.sectionLocalBody)
        ConsentSection(copy.sectionPermsTitle, copy.sectionPermsBody)
        ConsentSection(copy.sectionOptionalTitle, copy.sectionOptionalBody)
        ConsentSection(copy.sectionRightsTitle, copy.sectionRightsBody)

        TextButton(
          onClick = {
            runCatching {
              context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(PRIVACY_POLICY_URL)))
            }
          },
          modifier = Modifier.testTag("consent_open_policy_btn"),
        ) {
          Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.size(6.dp))
          Text(copy.readFullPolicy)
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier
          .widthIn(max = 640.dp)
          .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = onDecline,
          modifier = Modifier
            .weight(1f)
            .testTag("consent_disagree_btn"),
        ) {
          Text(copy.disagreeButton)
        }
        Button(
          onClick = onAccept,
          modifier = Modifier
            .weight(1f)
            .testTag("consent_agree_btn"),
        ) {
          Text(copy.agreeButton)
        }
      }
    }
  }
}

@Composable
private fun ConsentSection(title: String, body: String) {
  Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleSmall,
      fontWeight = FontWeight.SemiBold,
    )
    Text(
      text = body,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
