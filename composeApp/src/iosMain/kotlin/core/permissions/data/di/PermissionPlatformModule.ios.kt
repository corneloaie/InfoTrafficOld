package core.permissions.data.di

import core.permissions.camera.CameraPermissionServiceImpl
import core.permissions.data.model.Permission
import core.permissions.domain.PermissionsService
import core.permissions.location.LocationForegroundPermissionServiceImpl
import core.permissions.location.LocationServicePermissionServiceImpl
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

internal actual fun permissionPlatformModule(): Module = module {

    // Previous dependencies

    single<PermissionsService>(named(Permission.LOCATION_SERVICE_ON.name)) {
        LocationServicePermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.LOCATION_FOREGROUND.name)) {
        LocationForegroundPermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.CAMERA.name)) {
        CameraPermissionServiceImpl()
    }
}
