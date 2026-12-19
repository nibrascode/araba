# Nibras Araba

**Nibras Araba** is a local-first Android app for car owners by **Nibras Code** — garage,
maintenance, fuel, expenses, documents, diagnostics and the whole ownership lifecycle in one place.
Package: `com.nibrascode.araba` · Languages: 76, every screen fully translated — Azerbaijani, English,
Arabic (RTL), Russian, Turkish + 71 more (incl. Persian, Hebrew, Urdu and Pashto in RTL).

## Features

| Area | What it does |
|------|--------------|
| Garage & profiles | Multiple vehicles, global make/model/year catalog, model-specific specs and advisories, VIN scan |
| Maintenance | Service schedules by km/time, history, reminders, model-specific oil & attention catalog |
| Fuel & EV | Fuel log with receipt OCR, consumption analytics and spikes, EV charging sessions |
| Expenses | Categories, budgets with alerts, cost-per-km, forecasts, CSV/PDF export |
| Documents | Encrypted document vault (Android Keystore AES), expiry reminders, country presets (AZ: texniki pasport, texniki baxış, icbari sığorta, KASKO; SA, TR, RU, …) |
| Repairs, tyres, warranties | Repair log + quote audit, tyre rotation planner and DOT age check, part warranties, workshops |
| Fines & claims | Traffic fines and insurance claims tracking |
| Health & forecast | Unified health score, seasonal readiness, ownership cost forecast, resale passport PDF |
| Inspection | Pre-purchase inspection checklist with weighted red flags and PDF report |
| Reliability atlas | 98 make/model/generation groups (1996–2026): years to avoid, recommended years, risky engines/gearboxes, weak points, fixes and pre-purchase checks — surfaced in model advisories and inspection items ([source docs](docs/vehicle-reliability-atlas/)) |
| Diagnostics | OBD-II over Bluetooth Classic/BLE (ELM327), DTC catalog, live telemetry, engine-sound analysis (on-device FFT) |
| Trips & parking | GPS trip recorder, business/personal trips, parking spot + meter timer, car mode HUD |
| Safety | Roadside SOS, incident log, warning-light visual atlas |
| AI (optional) | Gemini assistant, warning-light / damage / receipt photo analysis, voice assistant |
| Cloud (optional) | Google sign-in, Firestore sync, shared family garage |
| Backup | Passphrase-encrypted JSON backup/restore, home-screen widget |

Without Firebase configuration all local features work; AI and cloud show "not configured".

## Build

Requirements: JDK 21, Android SDK (compileSdk 36.1, build-tools 36), no emulator needed for tests.

```bash
echo "sdk.dir=$ANDROID_HOME" > local.properties
./gradlew assembleDebug                 # app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest             # JVM + Robolectric tests
./gradlew lintDebug
./gradlew bundleRelease                 # R8-minified AAB (unsigned unless signing is configured)
```

Release signing: copy `keystore.properties.example` to `keystore.properties` (git-ignored) or set
`ARABA_KEYSTORE_FILE`, `ARABA_KEYSTORE_PASSWORD`, `ARABA_KEY_ALIAS`, `ARABA_KEY_PASSWORD`.

Version: `versionCode` / `versionName` in `app/build.gradle.kts` (scheme `MAJOR*1_000_000 + MINOR*1_000 + PATCH`).

## Firebase (optional)

See **[SETUP.md](SETUP.md)**: create the project, add `app/google-services.json`, enable Google
sign-in, Firestore (`firestore.rules`), App Check (Play Integrity) and Firebase AI Logic.
Gemini model ids are configurable in `gradle.properties` (`araba.ai.primaryModel`, `araba.ai.fallbackModel`).

## Privacy

See **[PRIVACY.md](PRIVACY.md)**. Public policy page: <https://m.nibrascode.com/araba/>
(use this URL in Play Console / AppGallery Connect). In-app: Settings › About & Privacy shows what is stored and sent,
and lets the user delete local data or their cloud account. Every runtime permission is preceded by
an in-app explanation.

## Project layout

```
app/src/main/java/com/nibrascode/araba/
  core/        database (Room), datastore, i18n, designsystem, export, firebase, notifications, obd, scanner, storage
  data/        calculators & catalogs (pure Kotlin, unit-tested), repositories (Room, Firestore, Gemini)
  ui/          Compose screens + Hilt ViewModels per feature
  navigation/  type-safe routes
```

## CI

`.github/workflows/android.yml` runs unit tests, lint and `assembleRelease`/`bundleRelease` on every push.
