# DailyPulse — GitHub Signed Release & Google Play Setup

## 1. Generate Your Upload Keystore (once, locally)
`app/build.gradle.kts` expects the key alias **`upload`**. Run:

```bash
keytool -genkeypair -v -storetype JKS \
  -keystore my-upload-key.jks \
  -alias upload \
  -keyalg RSA -keysize 2048 -validity 10000
```

Encode the keystore to Base64 (single line):
- **macOS:** `base64 -i my-upload-key.jks | tr -d '\n'`
- **Linux:** `base64 -w 0 my-upload-key.jks`
- **PowerShell:** `[Convert]::ToBase64String([IO.File]::ReadAllBytes("my-upload-key.jks"))`

> **Never commit `my-upload-key.jks` or passwords to Git.** Back up your keystore and passwords safely — losing them prevents updating your Play Store listing.

## 2. Add GitHub Repository Secrets
In your GitHub repo go to **Settings → Secrets and variables → Actions → New repository secret**, and add:

| Secret Name | Value |
|---|---|
| `RELEASE_KEYSTORE_BASE64` | Base64 output from Step 1 |
| `RELEASE_STORE_PASSWORD` | Keystore password |
| `RELEASE_KEY_PASSWORD` | Key password for alias `upload` |

## 3. Automated Signed Releases
Releases build and publish automatically on:
- **Every push to `main` / `master`:** Automatically reads `versionName` from `app/build.gradle.kts` (currently `v2.0.0`) and publishes/updates the latest GitHub Release.
- **Tag push:**
  ```bash
  git tag v2.0.0
  git push origin v2.0.0
  ```
- **Manual run:** Open **Actions → Build Signed APK & Release → Run workflow** (leave tag blank to auto-use `versionName`).

Behavior:
- **Without secrets set:** Automatically generates an ephemeral PKCS12 CI keystore (`alias = upload`), signs and verifies `DailyPulse-<tag>.apk`, and publishes it to GitHub Releases so builds always succeed.
- **With the 3 secrets above:** Uses your persistent upload keystore and publishes both `DailyPulse-<tag>.apk` (for seamless in-app over-install updates) and `DailyPulse-<tag>.aab` (for Google Play Store).

## 4. Google Play Console Compliance Checklist
- **App title:** `DailyPulse` (10 chars, no emojis/buzzwords/ALL CAPS).
- **Permissions:** Minimal only — `INTERNET`, `ACCESS_NETWORK_STATE`, `POST_NOTIFICATIONS` (runtime-requested on Android 13+), `RECEIVE_BOOT_COMPLETED`. No storage, location, camera, or install-packages permissions.
- **Network Security:** HTTPS-only (`usesCleartextTraffic="false"` + `network_security_config.xml`).
- **Government Disclaimer:** Displayed in-app under **Reminders & Bookmarks → Disclaimer & Privacy** (also copy into your Play Store description).
- **Data Safety Form:**
  - Collects user data? **No** (all notes, bookmarks, folders, syllabus progress, and quiz attempts remain on-device).
  - Shares data with third parties? **No**.
  - Ads SDK / Network: **Adsterra 320×50 web banner** (declare "Contains ads" in Play Console; review Play Ads policy before submitting or switch Play builds to Google AdMob).
- **Privacy Policy URL:** Host your privacy policy page (e.g. via GitHub Pages or a public URL) stating that DailyPulse stores study data locally and fetches public HTTPS RSS headlines only.
