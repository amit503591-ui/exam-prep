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

## 3. Trigger an Automated Signed Release
- **By tag push:**
  ```bash
  git tag v1.0.0
  git push origin v1.0.0
  ```
- **Or manually:** Open **Actions → Build Signed APK & Release → Run workflow**, enter a tag (e.g. `v1.0.0`), and click **Run workflow**.

The workflow works right away:
- **Without secrets yet:** Builds and publishes a verified, temporary CI-signed `DailyPulse-<tag>.apk` for direct testing (no Google Play AAB so you don't accidentally upload a one-time key).
- **With the 3 secrets above:** Builds and publishes both your permanent, Play-ready `DailyPulse-<tag>.apk` and `DailyPulse-<tag>.aab` attached to a new **GitHub Release**.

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
