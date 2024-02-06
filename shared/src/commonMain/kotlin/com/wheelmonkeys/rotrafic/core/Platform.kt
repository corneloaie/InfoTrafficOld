package com.wheelmonkeys.rotrafic.core

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
expect val currentDeviceLanguage: String
