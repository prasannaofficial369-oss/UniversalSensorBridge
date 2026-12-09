# Universal Sensor Bridge (Android app)

Android companion app for the **Universal Sensor Bridge**. It streams phone sensors,
camera, microphone and other I/O to a laptop over local Wi-Fi, and accepts commands
back from the laptop (torch, vibration, speech, photos, media control, and more).

## Requirements

- Android 8.0 (API 26) or newer
- The laptop-side Python bridge running on the same Wi-Fi network

## Build

The repository includes a GitHub Actions workflow that builds a debug APK on every push:

1. Open the **Actions** tab.
2. Select the latest **Build Universal Sensor Bridge APK** run.
3. Download the `UniversalSensorBridge-APK` artifact.

To build locally, open the project in Android Studio (JDK 17) or run:

```bash
gradle assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Setup

1. Start the laptop bridge and note its local IP and secret token.
2. Install the APK on the phone.
3. Enter the laptop IP (for example `192.168.1.45`) and the secret token.
4. Tap **Start Bridge** and allow the requested permissions.

## Project layout

```
app/                      Android application module
.github/workflows/        APK build workflow
build.gradle.kts          Root Gradle build
settings.gradle.kts       Gradle settings
gradle.properties         Gradle JVM/AndroidX settings
```
