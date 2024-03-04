package app.data.di

import com.wheelmonkeys.rotrafic.app.presentation.AppState
import com.wheelmonkeys.rotrafic.app.presentation.AppViewModel
import core.database.di.dataStoreModule
import com.wheelmonkeys.rotrafic.core.network.di.networkModule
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