package com.wheelmonkeys.rotrafic.android

import android.app.Application
import com.wheelmonkeys.rotrafic.app.data.di.appModule
import com.wheelmonkeys.rotrafic.core.debugBuild
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MainApplication)
            androidLogger()
            modules(appModule)
        }

        debugBuild()
    }
}
