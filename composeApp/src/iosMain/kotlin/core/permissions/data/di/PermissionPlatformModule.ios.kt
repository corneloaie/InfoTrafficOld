package core.permissions.data.di

import core.permissions.camera.CameraPermissionService
import core.permissions.data.model.Permission
import core.permissions.domain.PermissionsService
import core.permissions.location.LocationForegroundPermissionService
import core.permissions.location.LocationServicePermissionService
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

internal actual fun permissionPlatformModule(): Module = module {

    // Previous dependencies

    single<PermissionsService>(named(Permission.LOCATION_SERVICE_ON.name)) {
        LocationServicePermissionService()
    }
    single<PermissionsService>(named(Permission.LOCATION_FOREGROUND.name)) {
        LocationForegroundPermissionService()
    }
    single<PermissionsService>(named(Permission.CAMERA.name)) {
        CameraPermissionService()
    }
}
