# Quran First — Android

Native Android application for Quran First, built with Kotlin and Jetpack Compose.

## Current increment: first app shell

- Welcome screen and short onboarding journey.
- Explains Focus Control honestly as a best-effort Android screen-level feature.
- Lets the user continue without enabling Focus Control.
- Saves onboarding completion and a simple Focus Control preference locally with DataStore Preferences.
- Home dashboard shell with Quran Reader, Tilawah, Hafalan, and Focus Control entry points/status.
- No account, backend, network access, analytics, telemetry, advertising, or audio capture in this increment.

## Build

The GitHub Actions workflow uses Gradle 8.11.1 and JDK 17:

```bash
gradle testDebugUnitTest
gradle assembleDebug
gradle connectedDebugAndroidTest
```

The debug APK is published as a workflow artifact when the build job succeeds.

## Architecture decisions

See [ADR-0001](docs/adr/0001-ui-toolkit-storage-and-injection.md) for the approved Compose, DataStore Preferences, and manual dependency-wiring choices.

The initial minSdk 26 value is provisional and is not a final product device-support commitment.
