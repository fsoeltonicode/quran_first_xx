# ADR-0001: Android UI, Local Preferences, and Dependency Wiring

- **Status:** Accepted by product owner on 2 January 2027
- **Decision owners:** Product Owner
- **Scope:** First Android application shell
- **Related baseline:** `quran_first_ref/docs/05-technical-architecture.md`

## Context

The architecture baseline requires a native Kotlin Android application, a modular-monolith structure, inward dependency direction, local-only user data, and testable application/domain behavior. It intentionally left the UI toolkit, navigation implementation, local persistence technology, and dependency-injection framework open.

The product owner explicitly approved the following choices on 2 January 2027.

## Decisions

1. **UI:** Jetpack Compose with Material 3 for native Android screens and UI state rendering.
2. **Simple local preferences:** AndroidX DataStore Preferences for small app settings such as onboarding completion and user-selected preferences. This does not select the future database for Quran content, activity history, or progress.
3. **Dependency wiring:** manual constructor injection for the initial application shell. No DI framework is introduced.
4. **Structure:** keep the initial app as a small modular monolith. Add Gradle modules only when a concrete test/build boundary requires them.

## Consequences and constraints

- Compose screens render state and send user actions; they do not own Android permission operations, persistence details, focus rules, or verification qualification.
- DataStore stores only small local preference values. Sensitive Quran activity records, audio, and future progress storage require separate decisions.
- No network, account, analytics, telemetry, advertising, or remote diagnostics are introduced.
- Dependency versions are pinned; dynamic versions are prohibited.
- Navigation remains a small app-owned state flow for this first shell. A navigation framework is not selected by this ADR.
- This ADR does not approve Focus Control implementation, automatic recitation qualification, or a production release.

## Initial build baseline

The first preview build uses compile/target API 35 and min API 26 as a **provisional engineering baseline**, not a final device-support decision. The minimum supported Android version remains subject to a separate product/device-matrix decision before release.

## Validation

GitHub Actions is configured to run JVM unit tests, assemble a debug APK, and run Compose UI instrumentation tests on an Android emulator. The actual status is determined only by the workflow run for the exact source commit.
