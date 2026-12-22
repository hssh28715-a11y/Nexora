# Nexora

NEXORA — Premium Social Universe

NEXORA is an original premium social platform for Android, built with Kotlin, Jetpack Compose, Material 3, and Java 17.

## Project status

Stage 2, Premium UI and Navigation, adds the branded Compose experience and local presentation fixtures. Authentication, social persistence, messaging delivery, video playback, and backend features are intentionally not included yet.

**Build status: UNVERIFIED.** Stage 2 has not yet completed a successful build in this environment. A prior local build environment could not resolve Google's Android Maven and SDK download host, and a previous GitHub Actions run was held for required action. No APK is claimed for this stage.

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

## Stage 2 experience

- Dark luxury gold theme, custom NEXORA emblem, cinematic in-app splash, and welcome screen.
- Functional Compose navigation for Home, Explore, Reels, Messages, Profile, and the central Create action.
- Home, discovery, reels, profile, and conversation content is isolated under `preview/` and is strictly presentation data. Like/save toggles are local UI state only.
- Create uses Android's system photo picker, creates a bounded local image preview, and keeps caption text in the current screen only. It does not publish or upload content.
- Reels are image-based previews; playback is not implemented. Messaging previews are read-only; message delivery is not implemented.

## Android-phone workflow

The source can be browsed and edited from GitHub on a phone. To build without a local computer, open the repository's **Actions** tab, run or inspect the Android CI workflow, then download the `nexora-debug-apk` artifact from its completed run. Android installation may require allowing APK installs from the browser or file manager.

## Structure

```text
app/
  src/main/java/com/nexora/app/       # Android entry point and Compose app
    preview/                          # Local-only presentation fixtures
    ui/branding/                      # NEXORA emblem and wordmark
    ui/components/                    # Reusable Compose components
    ui/navigation/                    # Routes and five-destination navigation
    ui/screens/                       # Onboarding and Stage 2 screens
    ui/theme/                         # Dark luxury gold design tokens
  src/androidTest/                    # Compose UI tests
gradle/libs.versions.toml             # Central dependency and plugin versions
.github/workflows/android.yml         # Build, test, and APK artifact workflow
```

## Configuration and security

No Supabase configuration or credentials are needed in this foundation stage. Future client configuration must not include a Supabase service-role key or other server-side secrets. Keep local machine settings, signing keys, and generated build output out of version control.
