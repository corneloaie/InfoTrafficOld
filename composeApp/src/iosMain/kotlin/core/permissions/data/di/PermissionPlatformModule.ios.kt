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
        LocationServicePermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.LOCATION_FOREGROUND.name)) {
        LocationForegroundPermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.CAMERA.name), createdAtStart = true) {
        CameraPermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.GALLERY.name), createdAtStart = true) {
        GalleryPermissionServiceImpl()
    }
    single<PermissionsService>(named(Permission.PUSH_NOTIFICATIONS.name), createdAtStart = true) {
        NotificationsPermissionServiceImpl()
    }
}
