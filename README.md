# We-MenSafetyApp 🚨

A Women's Safety Android app built with **Jetpack Compose** that lets users save trusted emergency contacts and send an instant SOS alert via SMS with a single tap.

> ⚠️ **Note:** This is a learning/portfolio project built to demonstrate Android app development skills (Jetpack Compose, Navigation, Room, runtime permissions). It is **not production-hardened** — there's no backend, no authentication security, and contact data is stored locally and unencrypted. Please don't rely on it as a real safety tool without further development.

## Features

- 🔐 **Login & Registration screens** — simple UI flow (demo only, no real authentication/backend yet)
- 🆘 **One-tap SOS button** — sends an emergency SMS to all saved contacts
- 👥 **Emergency Contacts management** — add and view trusted contacts
- 💾 **Local persistence with Room** — emergency contacts are saved to a local SQLite database
- 📤 **Backup & Restore** — export/import saved contacts as a JSON file
- 🧭 **Jetpack Compose Navigation** — smooth screen-to-screen navigation (Login → Register → Home → Contacts)
- 🔑 **Runtime permission handling** — using Accompanist Permissions for SMS access

## Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Database | Room (SQLite) |
| Permissions | Accompanist Permissions |
| Async | Kotlin Coroutines |
| Build System | Gradle (Kotlin DSL), AGP 8.12.3 |

## Project Structure

```
app/src/main/java/com/example/wemensafetyapp/
├── MainActivity.kt              # App entry point, navigation graph, and all Compose screens
├── backup/
│   └── BackupHelper.kt          # JSON export/import of emergency contacts
├── data/
│   ├── dao/ContactDao.kt        # Room DAO for contact CRUD operations
│   ├── database/AppDatabase.kt  # Room database setup
│   └── entities/EmergencyContact.kt  # Contact data model
└── ui/theme/                    # Compose theme, colors, typography
```

## How It Works

1. **Login/Register** — enter demo credentials to reach the home screen.
2. **Add Contacts** — go to the Contacts screen and save trusted people's names and phone numbers.
3. **SOS Alert** — tap the SOS button on the Home screen. If SMS permission is granted, it sends an emergency message to every saved contact.

## Permissions Used

- `SEND_SMS` — to send the emergency alert
- `CALL_PHONE` — for potential future emergency-call feature
- `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` — for potential future location-sharing feature
- `READ_PHONE_STATE` — for SMS/telephony functionality

## Setup & Run

1. Clone the repo:
   ```
   git clone https://github.com/Tirangini/We-MenSafetyApp.git
   ```
2. Open in **Android Studio** (Meerkat/2024.3+ recommended, since this project uses AGP 8.12.3 and compileSdk 36).
3. Let Gradle sync complete.
4. Run on a **physical device** (recommended) since SMS sending doesn't work on emulators.

## Known Limitations / Future Improvements

- No real authentication (Login/Register are currently placeholders)
- No location-sharing in the SOS message yet (permissions are declared but not yet used)
- No encryption on locally stored contact data
- SMS sending requires an active SIM with SMS credit on the test device

## Author

Built by [Tirangini](https://github.com/Tirangini) as a hands-on Android development learning project.