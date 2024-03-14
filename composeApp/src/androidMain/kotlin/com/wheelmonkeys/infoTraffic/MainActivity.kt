package com.wheelmonkeys.infoTraffic


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import app.data.di.appModule
import app.presentation.ui.App
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.dsl.module

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startKoin {
            androidContext(applicationContext)
            androidLogger(level = Level.DEBUG)
            modules(listOf(module {
                single<ComponentActivity> { this@MainActivity }
            }, appModule))
        }

        setContent {
            App()
        }
    }
}
