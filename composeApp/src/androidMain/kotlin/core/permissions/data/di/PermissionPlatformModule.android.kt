package core.permissions.data.di

import core.permissions.camera.CameraPermissionServiceImpl
import core.permissions.data.model.Permission
import core.permissions.domain.PermissionsService
import core.permissions.gallery.GalleryPermissionServiceImpl
import core.permissions.location.LocationForegroundPermissionServiceImpl
import core.permissions.location.LocationServicePermissionServiceImpl
import core.permissions.notifications.NotificationsPermissionServiceImpl
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

internal actual val permissionPlatformModule: Module = module {

    single<PermissionsService>(named(Permission.LOCATION_SERVICE_ON.name)) {
        LocationServicePermissionServiceImpl(
            context = get(),
            locationManager = get(),
        )
    }
    single<PermissionsService>(named(Permission.LOCATION_FOREGROUND.name)) {
        LocationForegroundPermissionServiceImpl(
            context = get(),
            activity = inject(),
        )
    }

    single<PermissionsService>(named(Permission.CAMERA.name)) {
        CameraPermissionServiceImpl(
            context = get(),
            activity = inject()
        )
    }

    single<PermissionsService>(named(Permission.GALLERY.name)) {
        GalleryPermissionServiceImpl(
            context = get(),
            activity = inject()
        )
    }

    single<PermissionsService>(named(Permission.PUSH_NOTIFICATIONS.name)) {
        NotificationsPermissionServiceImpl(
            context = get(),
            activity = inject()
        )
    }
}
