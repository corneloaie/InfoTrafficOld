package com.wheelmonkeys.rotrafic.core

import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import java.util.Locale

class AndroidPlatform : Platform {
    override val name: String = "Android ${android.os.Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()
actual val currentDeviceLanguage: String
    get() = Locale.getDefault().language

fun debugBuild() {
    Napier.base(DebugAntilog())
}