# Nexora

NEXORA — Premium Social Universe

NEXORA is an original premium social platform for Android, built with Kotlin, Jetpack Compose, Material 3, and Java 17.

## Project status

Stage 1, Project Foundation, establishes the Android app, build configuration, CI, and a minimal branded launch screen. Social and backend features are intentionally not included yet.

**Build status: UNVERIFIED.** This environment cannot resolve Google's Android Maven and SDK download host; GitHub Actions is configured to install the SDK, build the app, and run tests on GitHub-hosted Ubuntu.

## Requirements

- JDK 17
- Android SDK 35 (installed automatically by Android Studio or the CI workflow)
- Android Gradle Plugin and Gradle versions are managed by the project

## Setup

1. Clone the repository and open its root folder in Android Studio.
2. Set Android Studio's Gradle JDK to JDK 17.
3. Accept the prompt to install Android SDK Platform 35 and allow Gradle sync to finish.

The app uses Kotlin, Jetpack Compose, Material 3, and Java 17. The application ID is `com.nexora.app`, and the minimum supported Android version is API 26.

## Build and test

For terminal builds, set `JAVA_HOME` to JDK 17 first and confirm `java -version` reports 17. GitHub Actions configures JDK 17 automatically. From the repository root:

```bash
./gradlew testDebugUnitTest assembleDebug
```

The instrumented Compose launch-screen test needs an Android emulator or connected device:

```bash
./gradlew connectedDebugAndroidTest
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions runs unit tests, the instrumented UI test on an Android emulator, and the debug APK build; the APK is available as a workflow artifact.

## Android-phone workflow

The source can be browsed and edited from GitHub on a phone. To build without a local computer, open the repository's **Actions** tab, run or inspect the Android CI workflow, then download the `nexora-debug-apk` artifact from its completed run. Android installation may require allowing APK installs from the browser or file manager.

## Structure

```text
app/
  src/main/java/com/nexora/app/       # Android entry point and Compose app
  src/main/java/com/nexora/app/ui/    # Shared app theme
  src/androidTest/                    # Compose UI tests
gradle/libs.versions.toml             # Central dependency and plugin versions
.github/workflows/android.yml         # Build, test, and APK artifact workflow
```

## Configuration and security

No Supabase configuration or credentials are needed in this foundation stage. Future client configuration must not include a Supabase service-role key or other server-side secrets. Keep local machine settings, signing keys, and generated build output out of version control.
