import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy
import java.util.Properties

data class ReleaseKeystoreConfig(
  val storeFile: String,
  val storePassword: String,
  val keyAlias: String,
  val keyPassword: String,
)

/**
 * Reads release signing settings from `keystore.properties` (root project) or from the
 * ARABA_KEYSTORE_FILE / ARABA_KEYSTORE_PASSWORD / ARABA_KEY_ALIAS / ARABA_KEY_PASSWORD
 * environment variables. Returns null when nothing is configured.
 */
fun loadReleaseKeystoreConfig(): ReleaseKeystoreConfig? {
  val props = Properties()
  val propsFile = rootProject.file("keystore.properties")
  if (propsFile.exists()) propsFile.inputStream().use { props.load(it) }
  fun value(prop: String, env: String): String? =
    props.getProperty(prop)?.takeIf { it.isNotBlank() } ?: System.getenv(env)?.takeIf { it.isNotBlank() }
  val store = value("storeFile", "ARABA_KEYSTORE_FILE") ?: return null
  val storeFile = rootProject.file(store)
  if (!storeFile.exists()) {
    logger.warn("Release keystore '$store' not found - release build will be unsigned.")
    return null
  }
  return ReleaseKeystoreConfig(
    storeFile = storeFile.absolutePath,
    storePassword = value("storePassword", "ARABA_KEYSTORE_PASSWORD") ?: return null,
    keyAlias = value("keyAlias", "ARABA_KEY_ALIAS") ?: "upload",
    keyPassword = value("keyPassword", "ARABA_KEY_PASSWORD") ?: return null,
  )
}

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
  alias(libs.plugins.google.services)
  alias(libs.plugins.hilt.android)
  alias(libs.plugins.kotlin.serialization)
}

android {
  namespace = "com.nibrascode.araba"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.nibrascode.araba"
    minSdk = 26
    targetSdk = 36
    versionCode = 1000100
    versionName = "1.1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

    // Gemini model ids used through Firebase AI Logic. Override in gradle.properties or with
    // -Paraba.ai.primaryModel=... when Google retires a model.
    val aiPrimaryModel = providers.gradleProperty("araba.ai.primaryModel").getOrElse("gemini-4-hydrogen")
    val aiFallbackModel = providers.gradleProperty("araba.ai.fallbackModel").getOrElse("gemini-3.5-flash-lite")
    buildConfigField("String", "AI_PRIMARY_MODEL", "\"$aiPrimaryModel\"")
    buildConfigField("String", "AI_FALLBACK_MODEL", "\"$aiFallbackModel\"")
  }

  // Release signing is optional. Provide either a keystore.properties file in the project root
  // (see keystore.properties.example) or the ARABA_* environment variables. When neither is
  // present, release builds are produced unsigned (sign them later with apksigner / Play App Signing).
  val releaseKeystore = loadReleaseKeystoreConfig()
  if (releaseKeystore != null) {
    signingConfigs {
      create("release") {
        storeFile = file(releaseKeystore.storeFile)
        storePassword = releaseKeystore.storePassword
        keyAlias = releaseKeystore.keyAlias
        keyPassword = releaseKeystore.keyPassword
      }
    }
  }

  buildTypes {
    release {
      isMinifyEnabled = true
      isShrinkResources = true
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      if (releaseKeystore != null) {
        signingConfig = signingConfigs.getByName("release")
      }
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

googleServices { missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN }

dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  implementation(libs.androidx.work.runtime.ktx)
  implementation(libs.androidx.glance.appwidget)
  implementation(libs.androidx.glance.material3)
  implementation(libs.mlkit.text.recognition)
  implementation(libs.mlkit.barcode.scanning)
  implementation(libs.coil.compose)
  implementation(libs.hilt.android)
  implementation(libs.hilt.navigation.compose)
  implementation(libs.hilt.work)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  implementation(libs.kotlinx.serialization.json)
  // Unused in Stage 1 - uncomment when needed in later stages:
  // implementation(libs.converter.moshi)
  implementation(libs.firebase.ai)
  implementation(libs.firebase.appcheck.playintegrity)
  debugImplementation(libs.firebase.appcheck.debug)
  implementation(libs.firebase.firestore)
  implementation(libs.firebase.auth)
  implementation(libs.androidx.credentials)
  implementation(libs.androidx.credentials.play.services)
  implementation(libs.googleid)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.androidx.room.testing)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  "ksp"(libs.hilt.compiler)
  "ksp"(libs.hilt.ext.compiler)
}

configurations.all {
  resolutionStrategy {
    force("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.21")
  }
}
