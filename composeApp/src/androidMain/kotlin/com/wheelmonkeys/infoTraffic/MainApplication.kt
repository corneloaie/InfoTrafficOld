package com.wheelmonkeys.infoTraffic

import android.app.Application
import debugBuild

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        debugBuild()
    }
}
