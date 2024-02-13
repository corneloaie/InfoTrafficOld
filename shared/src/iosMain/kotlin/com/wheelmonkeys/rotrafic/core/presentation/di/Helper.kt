package com.wheelmonkeys.rotrafic.core.presentation.di

import com.wheelmonkeys.rotrafic.app.data.di.appModule
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModule)
    }
}

fun debugBuild() {
    Napier.base(DebugAntilog())
}