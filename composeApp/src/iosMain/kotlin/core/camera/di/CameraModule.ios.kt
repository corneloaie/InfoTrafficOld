package core.camera.di

import core.camera.CameraService
import core.camera.CameraServiceImpl
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val cameraPlatformModule: Module = module {
    single<CameraService>(createdAtStart = true) { CameraServiceImpl() }
}