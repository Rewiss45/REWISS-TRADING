# REWISS Trading — Android starter project

This is a native Android dashboard prototype for REWISS. It is not connected to Exness or an MT5 Expert Advisor yet, and it cannot place trades in this state. Demo/Real are mode selectors only. The trading toggle is deliberately locked off until a secure execution backend is implemented and tested.

## Build the APK

### Android Studio
1. Install Android Studio and Android SDK Platform 35.
2. Open this folder as a project.
3. Allow Gradle sync to finish.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

### GitHub Actions
1. Create a private GitHub repository and upload this project.
2. Open **Actions** and run **Build REWISS APK** (or push to `main`).
3. Download the `REWISS-debug-apk` artifact from the completed workflow.

## Required before live trading
A secure backend/VPS service and MT5 EA/API bridge must be developed separately. Never put Exness passwords or trading credentials in the Android app. The backend must authenticate the user, validate account mode, enforce server-side risk limits, log every action, and provide a reliable emergency-stop mechanism. Test on an Exness demo account first.
