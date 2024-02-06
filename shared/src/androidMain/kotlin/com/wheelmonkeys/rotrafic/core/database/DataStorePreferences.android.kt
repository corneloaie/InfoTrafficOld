package com.wheelmonkeys.rotrafic.core.database

import android.content.Context
import org.koin.core.module.Module
import org.koin.dsl.module
import java.io.File


actual val dataStorePathModule: Module =
    module {
        single {
            dataStorePath(get())
        }
    }

fun dataStorePath(applicationContext: Context): String =
    File(applicationContext.filesDir, "datastore/$RO_TRAFFIC_PREFERENCES").path
