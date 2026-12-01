# FriendMap — Native Android Project (Phase 1)

**Developed by S&S — SAYOD AND SUBHON.**

## Overview
FriendMap is a native Android application built with **Kotlin**, **Jetpack Compose**, and **Material 3** (`com.ss.friendmap`).
This directory contains **Phase 1 — Foundation and Premium UI**:
- Official `FriendMap` & `S&S (SAYOD AND SUBHON)` branding
- Custom adaptive launcher icon (`ic_launcher`) and animated vector logo
- Splash Screen & Welcome Screen (with Create Account / Login UI previews)
- 5-tab Bottom Navigation preserving screen state:
  1. **Map** (dark interactive DEMO vector canvas, zoom/pan/center controls, OFF-by-default sharing consent preview)
  2. **Friends** (search, filters, separate online vs. sharing status, pending request actions, 4 discovery method previews)
  3. **Groups** (private circles, DEMO invite codes, create/leave group dialogs)
  4. **Meetups** (meetup cards, voluntary Check-In without live GPS reveal, create meetup dialog)
  5. **Profile** (FriendMap ID, personal QR preview, invite link preview, English/Russian/Tajik selector, Settings & About FriendMap)

## Phase 1 Privacy Guarantees
- **No GPS permission requested** in `AndroidManifest.xml` or at runtime.
- **No Firebase SDK connected** in Phase 1 (scheduled for Phase 2).
- **Location sharing is OFF by default**.
- All sample markers and profiles are explicitly labelled **DEMO**.

## Building `app-debug.apk` in Android Studio
Because the AI Studio build container is a Node.js web runtime (no JDK, Gradle, or Android SDK installed), compile and package the APK locally:

1. Download/export the `/friendmap-android` folder.
2. Open `/friendmap-android` in **Android Studio** (Ladybug / Meerkat or newer with JDK 17 and Android SDK 35).
3. Allow Android Studio to sync Gradle (or generate the Gradle wrapper with `gradle wrapper` if running CLI builds).
4. Run on an Android emulator or physical device (API 26+), or build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
   Output APK: `app/build/outputs/apk/debug/app-debug.apk`
5. Run Phase 1 unit tests:
   ```bash
   ./gradlew testDebugUnitTest
   ```

## Automated Release (GitHub Actions & Local Script)
1. **GitHub Actions (`.github/workflows/android-auto-release.yml`):**
   - Automatically runs unit tests and builds `app-debug.apk` and `app-release.apk` on pushes to `main` or manual dispatch.
   - Pushing a version tag (e.g. `git tag v1.0.0-phase1 && git push origin v1.0.0-phase1`) automatically publishes a GitHub Release with both APKs attached.
   - Optional repository secrets for signed releases: `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`.
2. **Local one-command script (`scripts/auto-release.sh`):**
   ```bash
   ./scripts/auto-release.sh
   ```
   Runs `testDebugUnitTest`, `assembleDebug`, and `assembleRelease`, copying APKs to `releases/`.

## Signed Release APK (Manual Android Studio Option)
1. In Android Studio: **Build > Generate Signed App Bundle / APK > APK**.
2. Create or select a release `.jks` keystore stored outside source control.
3. Select the `release` build variant and sign with V1/V2+ signatures.
