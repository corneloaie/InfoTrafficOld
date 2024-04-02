package core.permissions.data.di

import core.permissions.data.PermissionsRepositoryImpl
import core.permissions.data.model.Permission
import core.permissions.domain.PermissionsRepository
import core.permissions.domain.PermissionsService
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

/**
 * Expects a platform-specific module to be provided by the actual platform (Android, iOS, etc.).
 * This is a Kotlin Multiplatform concept.
 *
 * @return A Koin module that provides platform-specific dependencies.
 */
internal expect fun permissionPlatformModule(): Module

/**
 * A Koin module that includes the platform-specific module and provides the PermissionsRepository.
 */
val permissionsModule: Module = module {
    includes(permissionPlatformModule())

    /**
     * Provides a single instance of PermissionsRepositoryImpl whenever PermissionsRepository is required.
     */
    single<PermissionsRepository> {
        PermissionsRepositoryImpl()
    }
}

/**
 * Extension function for KoinComponent to get a PermissionsService for a specific Permission.
 *
 * @param permission The permission for which the service is required.
 * @return The PermissionsService associated with the given permission.
 */
internal fun KoinComponent.getPermissionService(permission: Permission): PermissionsService {
    val permissionService by inject<PermissionsService>(named(permission.name))
    return permissionService
}
