package app.data.di

import app.presentation.AppState
import app.presentation.AppViewModel
import core.database.di.dataStoreModule
import core.network.di.networkModule
import feed.data.di.feedModule
import login.data.di.loginModule
import splash.data.di.splashModule
import moe.tlaster.precompose.stateholder.SavedStateHolder
import org.koin.dsl.module

val featuresModules = listOf(
    dataStoreModule,
    networkModule,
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