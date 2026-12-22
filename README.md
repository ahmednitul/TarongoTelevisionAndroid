# তরঙ্গ টেলিভিশন — Android app

A native Android shell for the existing website, with full-screen WebView playback and OneSignal push initialization.

## Project settings
- Application ID: `com.tarangatelevision.app`
- Website: https://saddlebrown-armadillo-753569.hostingersite.com/android.php
- OneSignal App ID: `eaa63514-1aab-4b63-b1dc-e47887f317d5`
- OneSignal Android SDK: 5.9.2 (exact Stable pin)
- Firebase FCM v1 credentials were provisioned to the OneSignal app. No Firebase private key or `google-services.json` belongs in this project.

## Open and build
1. Open this folder in Android Studio (recent version with Android SDK 36 support).
2. Allow Gradle sync to complete.
3. Select the `app` run configuration and run on a physical Android device with Google Play Services.
4. For a distributable build, use **Build → Generate Signed Bundle / APK** and create your own release signing key.

The source project is provided; an APK has not been built or device-tested in this environment.

## Features
- Immersive full-screen mode; no app toolbar or navigation drawer.
- Website opens directly in WebView.
- JavaScript, DOM storage, cookies, third-party cookies and HTML5 media playback enabled for the site.
- Full-screen HTML5 video support.
- Android back button navigates WebView history before exiting.
- Original supplied logo used for launcher artwork.
- Supplied 37-frame GIF plays locally as the launch splash animation.
- OneSignal initializes in `Application.onCreate()` so notification cold starts can route through the launcher activity.
- Debug builds request notification permission and log the first real push subscription ID once.

## Push permission
The included verification helper intentionally requests notification permission in **debug builds only**. Before publishing a release, add a user-consented production permission request flow (Android 13+) at an appropriate onboarding point, then test notification delivery on a real device. OneSignal notification taps use the app's launch activity by default.

## OneSignal reporting
`.onesignal/telemetry` is set to `0` (keep setup reports local only).

## Security
Never place Firebase service-account JSON/private keys, OneSignal REST API keys, or other server secrets in the Android app. The FCM service-account credential was uploaded directly to OneSignal and is not included here. Revoke the exposed Firebase service-account key and generate a replacement.

## Build from a phone using GitHub Actions
1. Create a **private** GitHub repository.
2. Upload/extract the contents of this project into the repository root (including the hidden `.github` folder).
3. Open the repository's **Actions** tab and enable workflows if prompted.
4. Choose **Build Tarongo TV APK** → **Run workflow** (or push to `main`).
5. Open the completed run, scroll to **Artifacts**, and download `tarongo-tv-debug-apk`.
6. Extract the artifact ZIP and install the APK on your Android phone.

This workflow installs Gradle 8.13 on the hosted runner, so the project does not need a local Gradle wrapper. The debug APK is for testing/sideloading, not a Play Store release.


## Startup crash protection update

This version catches OneSignal initialization and debug-verification exceptions so a push-notification setup problem cannot prevent the TV WebView from launching. The GIF splash renderer also checks decoded dimensions before drawing.

**Push notification configuration note:** The Firebase Admin/service-account JSON uploaded to OneSignal is not the Android client configuration file. For reliable Android push delivery, the Firebase project's `google-services.json` (client config) and matching Google Services Gradle setup may also be required. Do not put a Firebase Admin private-key JSON file in this Android project or GitHub repository.


## Firebase Android client configuration

The Firebase Android client configuration for project `tarongo-tv` has been added at `app/google-services.json`. Its package name matches `com.tarangatelevision.app`, and its sender/project number matches the OneSignal FCM sender configured for this app. The Google Services Gradle plugin is enabled for the app module.

This file is an Android client configuration, not a Firebase Admin service-account private key. Never add an Admin service-account JSON/private key to this repository.
