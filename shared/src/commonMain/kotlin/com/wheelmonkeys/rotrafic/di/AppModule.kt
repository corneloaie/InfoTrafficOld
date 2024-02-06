package com.wheelmonkeys.rotrafic.di

import com.wheelmonkeys.rotrafic.auth.data.di.authModule
import com.wheelmonkeys.rotrafic.core.database.di.dataStoreModule
import com.wheelmonkeys.rotrafic.core.network.di.networkModule

val appModule = listOf(
    dataStoreModule,
    networkModule,
    authModule
)
