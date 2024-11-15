package core

import app.data.di.appModule
import com.mmk.kmpnotifier.extensions.onApplicationDidReceiveRemoteNotification
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration
import core.util.CommonLogger
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

fun initKoin() {
    startKoin {
        modules(appModule)
        createEagerInstances()
        logger(CommonLogger(level = Level.DEBUG))
    }
}

fun debugBuild() {
    Napier.base(DebugAntilog())
}

fun initNotifierManager() {
    NotifierManager.initialize(
        configuration =
            NotificationPlatformConfiguration.Ios(
                showPushNotification = true,
                askNotificationPermissionOnStart = false
            )
    )
}

fun onApplicationDidReceiveRemoteNotification(userInfo: Map<Any?, *>) {
    NotifierManager.onApplicationDidReceiveRemoteNotification(userInfo)
}
