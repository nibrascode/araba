# Nibras Araba — Firebase setup

The app works fully **without** Firebase: garage, logs, reminders, document vault, OBD, trips,
exports and encrypted backups are local. Google sign-in, cloud sync, shared garages and the AI
assistant need a Firebase project. Without `app/google-services.json` those screens show
"not configured" and their buttons are disabled.

Follow these steps once for the Nibras Code Firebase project.

## 1. Create the project and the Android app

1. <https://console.firebase.google.com> → **Add project** (e.g. `nibras-araba`). Google Analytics is not needed (the app has no analytics SDK).
2. **Project settings › General › Add app › Android**
   - Package name: `com.nibrascode.araba`
   - App nickname: `Nibras Araba`
3. Add SHA certificate fingerprints (Project settings › Your apps › Add fingerprint). Add **SHA-1 and SHA-256** for every key that signs builds you run:
   - **Debug key** (local builds): `./gradlew :app:signingReport` → variant `debug`.
   - **Upload key** (your release keystore):
     `keytool -list -v -keystore keys/araba-upload.jks -alias upload`
   - **Play App Signing key** (builds installed from Google Play): Play Console › Nibras Araba › Test and release › App integrity › App signing key certificate.
4. Download `google-services.json` and put it at **`app/google-services.json`**. It is git-ignored — do not commit it. (For CI, store it as a secret and write it to that path before building.)

## 2. Authentication (Google sign-in)

1. **Build › Authentication › Get started › Sign-in method › Google → Enable**, set the support email (nibrascode@gmail.com).
2. **Download `google-services.json` again** after enabling Google sign-in — the new file contains the OAuth web client that the app reads as `default_web_client_id`. Without it the app reports "Google Sign-In configuration missing".
3. Authentication › Settings › Authorized domains: no change needed for Android.

## 3. Cloud Firestore

1. **Build › Firestore Database › Create database** → database ID **`(default)`**, production mode, pick a region close to your users (e.g. `europe-west3` or `me-central2`).
   If you use a named database instead, set `firestore_database_id` in `app/src/main/res/values/firebase_applet_config.xml` and `firebase.json` to that id.
2. Deploy the security rules shipped in this repo:
   ```bash
   npm i -g firebase-tools
   firebase login
   firebase use --add            # select the project
   firebase deploy --only firestore:rules
   ```
   `firestore.rules` restricts `users/{uid}/**` to its owner and shared garages to their members.
   `firestore.test.js` contains emulator tests for the rules (`firebase emulators:exec --only firestore "node firestore.test.js"`).
3. Indexes: the app's queries use single-field indexes only (created automatically). If the console logs a "requires an index" link, open it to create the index.

## 4. App Check

1. **Build › App Check › Apps › Nibras Araba › Play Integrity → Register**. Use the SHA-256 of the **Play App Signing key**.
2. Debug builds use the debug provider: run a debug build, copy the debug token from logcat (`DebugAppCheckProvider`), and add it under **App Check › Apps › ⋮ › Manage debug tokens**.
3. After you see verified requests in the App Check metrics, **Enforce** App Check for Firestore, Authentication and Firebase AI Logic.

Release builds only pass Play Integrity when installed from Google Play (internal testing track is fine).

## 5. Firebase AI Logic (Gemini)

1. **Build › AI Logic › Get started** → choose the **Gemini Developer API** (no billing required for the default models).
2. The app uses `gemini-4-hydrogen` with fallback `gemini-3.5-flash-lite` (checked against <https://firebase.google.com/docs/ai-logic/models>, Dec 2026). To switch models without code changes, set in `gradle.properties` (or `-P` on the command line):
   ```properties
   araba.ai.primaryModel=gemini-4-hydrogen
   araba.ai.fallbackModel=gemini-3.5-flash-lite
   ```
3. Recommended: AI Logic › Settings › set per-user rate limits, and enforce App Check (step 4). The app also limits itself to 12 AI requests/minute and 300/day per device.

## 6. Release signing

See `keystore.properties.example`. Either create `keystore.properties` (git-ignored) or export
`ARABA_KEYSTORE_FILE`, `ARABA_KEYSTORE_PASSWORD`, `ARABA_KEY_ALIAS`, `ARABA_KEY_PASSWORD`. Then:

```bash
./gradlew bundleRelease   # app/build/outputs/bundle/release/app-release.aab
```

Without signing settings the release bundle is produced unsigned.

## 7. Play Console checklist (owner)

- Privacy policy URL: `https://m.nibrascode.com/araba/` (hosted on the NibrasCode privacy site; source text in `PRIVACY.md`). Enter it in Play Console › App content and in AppGallery Connect.
- Data safety form: see the table in `PRIVACY.md` (account info, app activity/records, photos, approximate/precise location used only on-device unless synced, no data sharing for ads).
- Account deletion URL: Play requires a web link too — point it at the "Deletion" section of the hosted privacy policy (email request) and mention the in-app path *Settings › About & Privacy › Your data*.
- Permissions declarations: foreground location only, no background location; Bluetooth `neverForLocation`.
