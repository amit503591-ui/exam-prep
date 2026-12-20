# Privacy Policy for DailyPulse

**Effective Date:** December 20, 2026

DailyPulse ("the App") is an independent, offline-first educational study companion built for competitive exam preparation.

## 1. Data Collection & Storage
- **No Account Required:** DailyPulse does not require sign-in, email, phone number, or personal profile information.
- **Local-Only Storage:** All bookmarks, custom study folders, personal notes, flashcard review schedules, syllabus checklists, mock test attempts, mistake books, and Pomodoro focus logs are stored **locally on your device** using Android Room and DataStore.
- **No Third-Party Tracking or Ads:** DailyPulse contains **no advertising SDKs**, **no analytics trackers**, and does **not** sell, rent, or share personal data with third parties.

## 2. Network Requests
When you manually trigger a current affairs refresh, the App fetches public headlines over encrypted **HTTPS** from:
- BBC News RSS (`https://feeds.bbci.co.uk/`)
- The Hindu RSS (`https://www.thehindu.com/`)

No user-identifiable information is transmitted during these requests.

## 3. Permissions Used
- `INTERNET` & `ACCESS_NETWORK_STATE` — To check connectivity and fetch public RSS headlines on request.
- `POST_NOTIFICATIONS` — Optional daily study reminder notifications (runtime-requested on Android 13+).
- `RECEIVE_BOOT_COMPLETED` — To re-schedule your opted-in daily study reminder after a device restart.

## 4. Non-Affiliation Disclaimer
DailyPulse is **not affiliated with, endorsed by, sponsored by, or representing any government agency or official examination authority**, including UPSC, SSC, RPSC, UPPSC, BPSC, MPPSC, MPSC, or any State PSC. All syllabus notes, mock patterns, and study summaries are compiled strictly for educational practice.

## 5. Data Deletion
You can clear all App data at any time by clearing storage in Android Settings or uninstalling the App.

## 6. Contact
For questions about this Privacy Policy, please open an issue in the DailyPulse GitHub repository or email `amit503591@gmail.com`.
