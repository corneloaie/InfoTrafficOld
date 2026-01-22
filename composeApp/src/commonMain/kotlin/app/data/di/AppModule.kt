package app.data.di

import addPost.data.di.addPostModule
import app.presentation.AppState
import app.presentation.AppViewModel
import core.camera.di.cameraPlatformModule
import core.database.di.dataStoreModule
import core.gallery.di.galleryPlatformModule
import core.network.di.networkModule
import core.pagination.di.paginationModule
import core.permissions.data.di.permissionPlatformModule
import core.permissions.data.di.permissionsModule
import core.resources.di.resourcesPlatformModule
import core.share.di.shareModule
import feed.data.di.feedModule
import login.data.di.loginModule
import onboarding.data.di.onboardingModule
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import postDetails.data.di.postDetailsModule
import register.data.di.registerModule
import splash.data.di.splashModule

/**
 * A list that holds all features modules to be included in the main application module (appModule). It includes:
 *  - dataStoreModule: Module responsible for data storage-related tasks
 *  - networkModule: Module responsible for network-related tasks
 *  - permissionsModule: Module responsible for permissions handling
 *  - onboardingModule: Module responsible for onboarding-related tasks
 *  - loginModule: Module responsible for login-related tasks
 *  - feedModule: Module responsible for feed-related tasks
 *  - splashModule: Module responsible for splash-related tasks
 *  - addPostModule: Module responsible for adding post-related tasks
 *
 * These modules are used to organise the app's functionalities into manageable and related sets of tasks.
 */
val featuresModules = listOf(
    dataStoreModule,
    networkModule,
    permissionPlatformModule,
    paginationModule,
    permissionsModule,
    cameraPlatformModule,
    galleryPlatformModule,
    resourcesPlatformModule,
    shareModule,
    onboardingModule,
    registerModule,
    loginModule,
    feedModule,
    splashModule,
    addPostModule,
    postDetailsModule,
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
    viewModelOf(::AppViewModel)
    single { AppState() }
}
