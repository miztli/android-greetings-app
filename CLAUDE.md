# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Build
./gradlew build
./gradlew assembleDebug
./gradlew assembleRelease

# Test
./gradlew test                    # Unit tests (JVM)
./gradlew connectedAndroidTest    # Instrumented tests (requires device/emulator)

# Single test class
./gradlew test --tests "com.example.greetingcardapplication.ExampleUnitTest"

# Lint
./gradlew lint

# Clean
./gradlew clean
```

## Architecture

Single-activity Jetpack Compose app using Material3. The entire UI lives in composable functions — no Fragments, no XML layouts.

- `MainActivity.kt` — entry point, sets up edge-to-edge display, hosts the `Greeting()` composable
- `ui/theme/` — Material3 theme with dynamic color support (Android 12+), color palette, and typography

## Key Tech

- **Language/UI:** Kotlin + Jetpack Compose
- **Design system:** Material3 (androidx.compose.material3)
- **Min SDK:** 29 (Android 10), Target/Compile SDK: 36
- **Build:** Gradle 9.1.0 with Kotlin DSL (`.kts`), version catalog at `gradle/libs.versions.toml`
- **Testing:** JUnit 4 for unit tests, Espresso + `ui-test-junit4` for instrumented tests
- **Docs:** Add details about every new composable view created to the Architecture section on this file