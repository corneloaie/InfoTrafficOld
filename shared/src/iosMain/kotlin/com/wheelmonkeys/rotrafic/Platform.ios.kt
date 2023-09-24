package com.wheelmonkeys.rotrafic

import androidx.compose.ui.window.ComposeUIViewController
import com.wheelmonkeys.rotrafic.auth.presentation.LoginScreen
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

@Suppress("unused", "FunctionName")
fun MainViewController() = ComposeUIViewController { LoginScreen() }

actual fun getPlatform(): Platform = IOSPlatform()