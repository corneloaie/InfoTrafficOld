package com.wheelmonkeys.rotrafic.core.database

import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

actual val dataStorePathModule: Module =
    module {
        single {
            dataStorePath()
        }
    }


@OptIn(ExperimentalForeignApi::class)
fun dataStorePath() : String {
    val documentDirectory: NSURL? = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = false,
        error = null,
    )
    return (requireNotNull(documentDirectory).path + "/$RO_TRAFFIC_PREFERENCES")
}
