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

internal expect fun platformModule(): Module

val permissionsModule: Module = module {
    includes(platformModule())

    single<PermissionsRepository> {
        PermissionsRepositoryImpl()
    }
}

internal fun KoinComponent.getPermissionService(permission: Permission): PermissionsService {
    val permissionDelegate by inject<PermissionsService>(named(permission.name))
    return permissionDelegate
}