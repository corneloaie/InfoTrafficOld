# InfoTraffic - Project Overview

## Project Overview

InfoTraffic is a Kotlin Multiplatform (KMP) mobile application targeting Android and iOS. It utilizes **Compose Multiplatform** to share both business logic and UI code across platforms. 

The application appears to be a traffic information and reporting tool, with features like `feed`, `login`, `register`, `profile`, `notifications`, `addPost`, `postDetails`, `chat`, and features requiring location, camera, and gallery permissions.

**Main Technologies:**
*   **Language:** Kotlin (Version 2.2.20-RC2)
*   **Multiplatform Framework:** Kotlin Multiplatform
*   **UI Framework:** Compose Multiplatform
*   **Networking:** Ktor Client
*   **Dependency Injection:** Koin
*   **Image Loading:** Coil
*   **Asynchronicity:** Kotlinx Coroutines & Flow
*   **Storage:** AndroidX DataStore
*   **Analytics/Crash Reporting:** Firebase Analytics & Crashlytics
*   **Navigation:** Jetpack Navigation Compose (`androidx.navigation:navigation-compose`)
*   **Testing:** Assertk, Turbine, Mokkery

## Architecture & Development Conventions

The project follows a **Feature-Based Module Structure** within `composeApp/src/commonMain/kotlin`. Each feature (e.g., `feed`, `login`, `app`) typically contains:
*   `data/`
*   `domain/`
*   `presentation/`

### Presentation Layer Architecture (MVI / Unidirectional Data Flow)

The presentation layer strictly adheres to a unidirectional data flow (UDF) architecture, resembling MVI or an advanced MVVM pattern, orchestrated by a custom `BaseViewModel` located in `core.base.BaseViewModel`.

**Key Concepts:**
*   **`UI_STATE`**: A single immutable state object representing the entire UI state for a screen.
*   **`INTENT`**: Represents user actions or view lifecycle events (e.g., `LoadData`, `ButtonClicked`).
*   **`PARTIAL_UI_STATE`**: An intermediate state change resulting from an intent.
*   **`EFFECT`**: One-off events that don't belong in the UI state, such as navigation, showing a toast, or displaying a snackbar. Sent via a conflated channel.

**ViewModel Workflow:**
1.  The View sends an `INTENT` to the ViewModel via `acceptIntent(intent)`.
2.  The ViewModel transforms the intent into a flow of `PARTIAL_UI_STATE` via the abstract `mapIntents(intent)` function.
3.  The abstract `reduceUiState(previousState, partialState)` function takes the previous state and the partial state to generate a new, updated `UI_STATE`.
4.  The View observes `uiState` (`StateFlow`) and `effect` (Flow of `EFFECT`) to render updates.
5.  State persistence across process death is handled automatically using `SavedStateHandle` inside `BaseViewModel`.

## Building and Running

The project uses Gradle (via Gradle Wrapper) for dependency management and building.

**Android:**
*   **Build Debug APK:** `./gradlew assembleDebug`
*   **Run on connected Android device/emulator:** Open the project in Android Studio and run the `composeApp` (or `app`) configuration, or use `./gradlew installDebug`.
*   **Run tests:** `./gradlew test` or `./gradlew testClasses`

**iOS:**
*   Open the `iosApp/iosApp.xcworkspace` (or `.xcodeproj`) in Xcode.
*   Select an iOS Simulator or a connected device and press the **Run** button (Cmd + R).
*   *Note:* Ensure you have the necessary Xcode environment set up for Kotlin Multiplatform iOS development.

## Project Structure Highlights

*   `composeApp/`: Contains the KMP shared code.
    *   `src/commonMain/`: Shared Kotlin logic and Compose UI.
    *   `src/androidMain/`: Android-specific implementations and Application setup.
    *   `src/iosMain/`: iOS-specific implementations.
*   `iosApp/`: The iOS application entry point and Xcode project files.
*   `gradle/libs.versions.toml`: Centralized dependency version management (Version Catalogs).