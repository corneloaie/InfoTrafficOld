package com.wheelmonkeys.rotrafic.di

import com.wheelmonkeys.rotrafic.auth.data.di.authModule
import com.wheelmonkeys.rotrafic.core.network.di.networkModule

val appModule = listOf(
    networkModule,
    authModule
)
