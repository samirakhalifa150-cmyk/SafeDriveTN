# SafeDrive TN — Android prototype

Bilingual Arabic/French road-safety awareness app for the competition brief.

## Included
- Arabic/French language switch
- Pre-trip checklist
- Distraction-reduction driving reminder screen
- Road-safety tips
- Post-trip self-assessment score

## Important scope and safety notes
This is an offline educational prototype. It does **not** detect crashes, fatigue, speeding, road hazards, or driver behavior automatically. The score is a self-assessment, not a scientific driving rating. The app intentionally does not request location, contacts, microphone, camera, or phone permissions.

## Build an installable APK
Requirements: Android Studio (or Android SDK), JDK 17+, internet for the first Gradle dependency/plugin resolution.

1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Find the APK at `app/build/outputs/apk/debug/app-debug.apk`.

Application ID: `tn.safedrive`
Minimum Android: 6.0 (API 23)

## Build in GitHub Actions (without Android Studio)
1. Create a new GitHub repository and upload the contents of this project folder.
2. Open the repository's **Actions** tab.
3. Run **Build Android APK** using **Run workflow** (or push to `main`).
4. When the workflow succeeds, open its run and download the `SafeDriveTN-debug-apk` artifact.
5. Extract the artifact and install `app-debug.apk` on an Android phone. For a public competition release, create a signed release APK in Android Studio.
