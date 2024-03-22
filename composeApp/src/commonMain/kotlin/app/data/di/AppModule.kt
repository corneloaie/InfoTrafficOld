package app.data.di

import app.presentation.AppState
import app.presentation.AppViewModel
import core.database.di.dataStoreModule
import core.network.di.networkModule
import core.permissions.data.di.permissionsModule
import feed.data.di.feedModule
import login.data.di.loginModule
import moe.tlaster.precompose.stateholder.SavedStateHolder
import onboarding.data.di.onboardingModule
import org.koin.dsl.module
import splash.data.di.splashModule

/**
 * A list of Koin modules, each representing a specific feature layer or a core functionality layer in the application.
 *
 * This list includes the following modules:
 * - dataStoreModule: Handles data persistence operations in the application.
 * - networkModule: Provides necessary dependencies for network communication.
 * - permissionsModule: Manages the permissions required by the application.
 * - onboardingModule: Provides dependencies used during the onboarding process of the application.
 * - loginModule: Is responsible for dependencies needed for user login functionality.
 * - feedModule: Provides dependencies for maintaining and managing user feeds.
 * - splashModule: Manages dependencies required for the splash screen of the application.
 *
 * This list of modules is included in the main application module to provide these features to the entire application.
 */

val featuresModules = listOf(
    dataStoreModule,
    networkModule,
    permissionsModule,
    onboardingModule,
    loginModule,
    feedModule,
    splashModule
)

/**
 * The central module defining properties of the application (appModule).
 *
 * This module includes all necessary feature modules (featuresModules) to provide required functionalities across the app.
 *
 * Definitions in the current module include:
 * 1. A factory for creating AppViewModel instances, requesting necessary parameters from Koin.
 * 2. A singleton (single) defining AppState object, which contains the application's state.
 * 3. A singleton (single) defining SavedStateHolder object with provided constant parameters ("root" and null).
 *
 * Note: In the context of Koin DI framework, "factory" specifies a definition that should be created anew each time it is required,
 *       while "single" specifies a singleton definition, which is created once and shared.
 */
val appModule = module {
    includes(featuresModules)
    factory { AppViewModel(get(), get()) }
    single { AppState() }
    single { SavedStateHolder("root", null) }
}