# Nibras Araba — Privacy Policy

_Effective date: 9 December 2026_

Published at: <https://m.nibrascode.com/araba/> (English; other languages via the language menu).

Nibras Araba ("the app", package `com.nibrascode.araba`) is published by **Nibras Code**.
This policy explains what the app stores, what leaves your device and why, and how to delete it.

Contact: **nibrascode@gmail.com**

## 1. Summary

- The app is **local-first**. Your garage, logs, documents and photos are stored on your device and every core feature works offline without an account.
- Online features — **Google sign-in, cloud sync, shared garages and the AI assistant** — are optional. Data is sent only when you use them.
- There are **no ads, no analytics SDKs, no data selling and no cross-app tracking**.
- You can delete local data and your cloud account from inside the app at any time (Settings › About & Privacy › Your data).

## 2. Data stored on your device

| Data | Purpose |
|------|---------|
| Vehicles (make, model, year, plate, VIN, odometer, specs) | Garage, reminders, calculations |
| Maintenance, repair, tyre, fuel, EV-charging, expense, fine, trip, inspection and warranty records | Logs, analytics, forecasts, PDF/CSV exports |
| Documents (insurance, registration, inspection, licences) and photos | Document vault and records. Vault files are encrypted with AES using a key kept in the Android Keystore. |
| Parking spots and recorded trips (GPS coordinates) | Parking finder and trip log |
| Bluetooth name/address of your car or OBD-II adapter | Car-connect reminder and OBD diagnostics |
| App settings (language, country, currency, units, theme) | Personalisation |

This data stays in the app's private storage. Android system backup and device-transfer are disabled for the app; use the in-app **encrypted backup** (protected by a passphrase you choose) to move data.

## 3. Data that leaves your device (only when you use the feature)

All online services are provided by **Google Firebase** (Google LLC), acting as our processor.

| Feature | Data sent | Where |
|---------|-----------|-------|
| Google sign-in | Google account name, email address, Firebase user ID | Firebase Authentication |
| Cloud sync (when you tap upload/download) | A copy of your vehicles and records listed in section 2 (excluding vault files and photos), device name, record counts, timestamps | Cloud Firestore, stored under your user ID |
| Shared garage | Garage name, invite code, members' display names and user IDs, entries you share (title, category, odometer, amount, notes) | Cloud Firestore, visible to garage members |
| AI assistant, AI diagnosis, receipt/dashboard-light/damage photo analysis, AI advisories | Your question or prompt, the relevant vehicle details and records, and any photo you attach | Google Gemini via Firebase AI Logic. Requests are not used by us for any other purpose. See Google's terms for Gemini API data handling. |
| App integrity check | Device attestation token (no personal content) | Firebase App Check |

**Not sent:** engine-sound recordings are analysed on the device and never stored or uploaded (only a text summary goes to the AI if you ask for a diagnosis). Text recognition (OCR) and barcode/VIN scanning use on-device ML Kit. Location is never collected in the background.

Voice commands use Android's speech-recognition service on your device; that service is provided by your device/OS vendor (usually Google) under its own privacy terms.

## 4. Permissions

| Permission | Used for | When |
|------------|----------|------|
| Location (approximate/precise) | Trip recording, saving a parking spot, car-mode speed | Only while you use these features; never in the background |
| Microphone | Engine-sound check | Only while you record |
| Nearby devices / Bluetooth | Connecting to an OBD-II adapter; car-connect reminder | Only after you enable these features |
| Notifications | Maintenance, document-expiry and parking reminders | When reminders are due |
| Run at startup | Re-scheduling reminders after a reboot | After device restart |
| Internet / network state | Optional online features | When you use them |

The app shows an explanation before each runtime permission request. Every permission is optional; if you decline, only the related feature is unavailable.

## 5. Retention and deletion

- **Local data** remains until you delete it, uninstall the app, or use **Settings › About & Privacy › Your data › Delete local data**.
- **Cloud data** remains until you delete it. **Settings › About & Privacy › Your data › Delete account and cloud data** permanently deletes your synced vehicles and records, your profile, garages you own (with their invites and entries), your entries in other garages, your membership, and your sign-in account.
- If you cannot access the app, email **nibrascode@gmail.com** from the Google account you used and we will delete your account and data within 30 days.

## 6. Security

Data in transit to Firebase is encrypted with TLS. Firestore security rules restrict each user's data to that user (and shared garages to their members). Vault documents are encrypted on the device.

## 7. Children

The app is intended for vehicle owners and is not directed at children under 13.

## 8. Changes

We will update this page and the effective date when the policy changes. Significant changes will be announced in the app.
