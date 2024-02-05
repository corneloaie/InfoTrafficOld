package com.wheelmonkeys.rotrafic.core.presentation.util

import androidx.compose.ui.window.ComposeUIViewController
import com.wheelmonkeys.rotrafic.auth.presentation.LoginScreen
import platform.Foundation.NSLocale
import platform.Foundation.preferredLanguages
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

@Suppress("unused", "FunctionName")
fun MainViewController() = ComposeUIViewController { LoginScreen() }

actual fun getPlatform(): Platform = IOSPlatform()
actual val currentDeviceLanguage: String
    get() =  NSLocale.preferredLanguages.first().toString().substring(0..1)