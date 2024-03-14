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

val featuresModules = listOf(
    dataStoreModule,
    networkModule,
    permissionsModule,
    onboardingModule,
    loginModule,
    feedModule,
    splashModule
)

val appModule = module {
    includes(featuresModules)
    factory { AppViewModel(get(), get()) }
    single { AppState() }
    single { SavedStateHolder("root", null) }
}