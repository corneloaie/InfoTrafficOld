# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

InfoTraffic is a Kotlin Multiplatform (KMP) traffic reporting app targeting Android and iOS, using Compose Multiplatform for shared UI and business logic. Package: `com.wheelmonkeys.InfoTraffic`.

## Build Commands

```bash
./gradlew assembleDebug          # Build debug APK
./gradlew bundleRelease          # Build release AAB (needs STORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD env vars)
./gradlew installDebug           # Install debug APK on connected device
./gradlew test                   # Run all tests
./gradlew clean                  # Clean build
```

## Architecture

**MVI / Unidirectional Data Flow** built on `BaseViewModel<UI_STATE, PARTIAL_UI_STATE, INTENT, EFFECT>` in `core/base/BaseViewModel.kt`.

Flow: View → `acceptIntent(intent)` → `mapIntents(intent): Flow<PARTIAL_UI_STATE>` → `reduceUiState(prev, partial): UI_STATE` → View observes `uiState: StateFlow` and `effect: Flow<EFFECT>`.

State auto-persists via `SavedStateHandle` with JSON serialization. Effects use a conflated channel for one-off events (navigation, toasts).

**Feature module structure** — each feature under `composeApp/src/commonMain/kotlin/` follows:
```
feature/
├── data/
│   ├── di/              # Koin module
│   ├── model/           # DTOs
│   └── *RepositoryImpl  # Repository implementations
├── domain/
│   ├── model/           # Domain models
│   └── *Repository      # Repository interfaces
└── presentation/
    ├── *ViewModel        # MVI ViewModel
    ├── *Intent           # User actions
    ├── *State            # UI state + PartialState sealed interface
    ├── *Effect           # One-off side effects
    └── ui/              # Composable screens
```

Features: feed, login, register, onboarding, splash, addPost, postDetails, chat, notifications, profile.

## Key Tech Stack

- **Kotlin 2.2.20-RC2**, Compose Multiplatform 1.9.0-rc01, Material3
- **Networking:** Ktor 3.2.3 (ContentNegotiation, HttpCache, Logging). Base URL: `https://api.rotrafic.online/api/v1`
- **DI:** Koin 4.1.1 — modules composed in `app/data/di/AppModule.kt`
- **Navigation:** Jetpack Navigation Compose with `@Serializable` typed routes defined in `app/domain/AppRoutes.kt`
- **Storage:** AndroidX DataStore (preferences only, no SQLite)
- **Image loading:** Coil 3 multiplatform
- **Logging:** Napier
- **Firebase:** Analytics + Crashlytics
- **Dependencies managed via** `gradle/libs.versions.toml` version catalog

## Testing

Tests live in `composeApp/src/commonTest/kotlin/`. Stack:
- **kotlin-test** for assertions and test runner
- **AssertK** for fluent assertions
- **Turbine** for Flow testing
- **Mokkery** for mocking (KMP-compatible)
- **kotlinx-coroutines-test** with `UnconfinedTestDispatcher` for coroutine testing

Tests follow the pattern: mock repositories → create ViewModel → accept intents → assert state/effects.

## Platform Source Sets

- `commonMain/` — shared logic and Compose UI
- `androidMain/` — Android-specific implementations (MainActivity, MainApplication, FileProvider, platform services)
- `iosMain/` — iOS-specific implementations
- `commonTest/` — shared tests

## CI/CD

- **Release:** `.github/workflows/android-publish.yml` triggers on push to `main`, builds AAB, uploads to Google Play (internal track, draft)
- **Version code** derived from `GITHUB_RUN_NUMBER` in CI
- **Dependabot** configured for Gradle and GitHub Actions updates against `development` branch
- **Main branch for PRs:** `development`
