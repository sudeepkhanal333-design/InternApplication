# InternHub

A small, offline-first Android app that helps students in Nepal discover and apply for internships. It was built from an Android Studio starter project and turns it into a complete, usable app with login, registration, a searchable internship feed and persisted applications.

> **Demo account:** `demo@intern.np` / `demo123`

## Features

- **Login** with email + password, inline validation and a one-tap demo account.
- **Registration** with first/last name, email, phone, gender, password and terms agreement.
- **Local accounts** stored in `SharedPreferences`; passwords are saved as salted SHA-256 hashes, never in plain text.
- **Internship feed** with 9 sample openings, colour-coded company avatars, work-mode badges (remote / on-site / hybrid / part-time), stipend and duration.
- **Live search** by role, company, location or work mode, with an empty state.
- **Apply flow** with a confirmation dialog; applications are saved per user and the button switches to “Applied ✓” across restarts.
- **Session touches**: last used email is remembered, personalised greeting, logout and press-back-to-exit confirmation.
- **Edge-to-edge UI** that respects system bars on modern Android versions, Material 3 components and a consistent light theme.

## Screens

| Login | Register | Home |
| --- | --- | --- |
| ![Login screen](docs/screenshots/login.png) | ![Register screen](docs/screenshots/register.png) | ![Home screen](docs/screenshots/home.png) |

## Tech stack

- Java 11
- Android Gradle Plugin 9.4, Gradle 9.6
- `minSdk 24`, `targetSdk 37`, `compileSdk 37`
- Material Components 1.10 (Material 3)
- AndroidX AppCompat, Activity, RecyclerView, ConstraintLayout
- No backend and no network permission required — everything runs offline.

## Project structure

```
app/src/main/java/com/example/internapplication/
├── BaseActivity.java              # Edge-to-edge + system bar insets
├── LoginActivity.java             # Email/password login
├── RegisterActivity.java          # Account creation
├── HomeActivity.java              # Search, list, apply, logout, exit dialog
├── InternshipAdapter.java         # RecyclerView adapter
├── Model/
│   ├── InternItem.java            # Internship data model + colour palette
│   └── User.java                  # Registered user model
└── data/
    ├── ApplicationStore.java      # Persisted applications per user
    ├── InternshipRepository.java  # Offline sample data
    ├── UserStore.java             # Local account storage + validation
    └── HashUtils.java             # SHA-256 helper
```

## Build and run

1. Open the project in Android Studio (or use the command line).
2. Make sure `local.properties` points at your Android SDK (`sdk.dir=...`).
3. Build the debug APK:

   ```bash
   ./gradlew assembleDebug
   ```

4. Install it on a connected device or emulator:

   ```bash
   ./gradlew installDebug
   ```

5. Run the host unit tests:

   ```bash
   ./gradlew testDebugUnitTest
   ```

6. Run the on-device tests (requires a connected emulator/device):

   ```bash
   ./gradlew connectedDebugAndroidTest
   ```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Notes on data

This is a demo/learning project, so data lives only on the device:

- Users are stored in the `intern_app_prefs` SharedPreferences file.
- Applications are stored as a set of internship IDs per user email.
- Clearing app data resets accounts (the demo account is recreated automatically).

For a production app, replace `UserStore` and `ApplicationStore` with a real backend and authentication service.

## License

This project is available for learning and portfolio use.
