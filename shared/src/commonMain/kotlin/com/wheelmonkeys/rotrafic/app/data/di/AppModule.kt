package com.wheelmonkeys.rotrafic.app.data.di

import com.wheelmonkeys.rotrafic.app.presentation.AppScreenModel
import com.wheelmonkeys.rotrafic.app.presentation.AppState
import com.wheelmonkeys.rotrafic.auth.data.di.authModule
import com.wheelmonkeys.rotrafic.core.database.di.dataStoreModule
import com.wheelmonkeys.rotrafic.core.network.di.networkModule
import org.koin.dsl.module

val featuresModules = listOf(
    dataStoreModule,
    networkModule,
    authModule
)

val appModule = module {
    includes(featuresModules)
    single { AppScreenModel(get()) }
    single { AppState() }
}