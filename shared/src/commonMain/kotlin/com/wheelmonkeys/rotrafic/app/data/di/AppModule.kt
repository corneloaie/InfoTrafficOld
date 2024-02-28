package com.wheelmonkeys.rotrafic.app.data.di

import com.wheelmonkeys.rotrafic.app.presentation.AppState
import com.wheelmonkeys.rotrafic.app.presentation.AppViewModel
import com.wheelmonkeys.rotrafic.core.database.di.dataStoreModule
import com.wheelmonkeys.rotrafic.core.network.di.networkModule
import com.wheelmonkeys.rotrafic.feed.data.di.feedModule
import com.wheelmonkeys.rotrafic.login.data.di.loginModule
import com.wheelmonkeys.rotrafic.splash.data.di.splashModule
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