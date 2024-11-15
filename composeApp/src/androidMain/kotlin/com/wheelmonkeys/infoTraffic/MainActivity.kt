package com.wheelmonkeys.infoTraffic


import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.data.di.appModule
import app.presentation.ui.App
import com.mmk.kmpnotifier.extensions.onCreateOrOnNewIntent
import com.mmk.kmpnotifier.notification.NotifierManager
import core.util.CommonLogger
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.dsl.module

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        NotifierManager.onCreateOrOnNewIntent(intent)

        if (GlobalContext.getOrNull() == null) {
            startKoin {
                logger(CommonLogger(level = Level.DEBUG))
                modules(
                    listOf(
                        module {
                            single<ComponentActivity> { this@MainActivity }
                        },
                        module {
                            single { applicationContext }
                        },
                        appModule
                    )
                )

                createEagerInstances()
            }
        }

        enableEdgeToEdge()

        setContent {
            App()
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        NotifierManager.onCreateOrOnNewIntent(intent)
    }
}
