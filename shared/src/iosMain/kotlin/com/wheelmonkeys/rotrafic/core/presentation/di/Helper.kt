package com.wheelmonkeys.rotrafic.core.presentation.di

import com.wheelmonkeys.rotrafic.di.appModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModule)
    }
}