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

    single<PermissionsService>(named(Permission.LOCATION_SERVICE_ON.name)) {
        LocationServicePermissionService(
            context = get(),
            locationManager = get(),
        )
    }
    single<PermissionsService>(named(Permission.LOCATION_FOREGROUND.name)) {
        LocationForegroundPermissionService(
            context = get(),
            activity = inject(),
        )
    }

    single<PermissionsService>(named(Permission.CAMERA.name)) {
        CameraPermissionService(
            context = get(),
            activity = inject()
        )
    }
}
