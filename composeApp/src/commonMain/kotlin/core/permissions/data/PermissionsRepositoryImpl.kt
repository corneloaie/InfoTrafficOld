package core.permissions.data

import core.permissions.data.di.getPermissionService
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsRepository
import kotlinx.coroutines.flow.Flow
import org.koin.core.component.KoinComponent
import pro.respawn.apiresult.ApiResult

/**
 * Implementation of the PermissionsRepository interface.
 * This class is responsible for managing permissions.
 * It uses Koin for dependency injection.
 */
internal class PermissionsRepositoryImpl : PermissionsRepository, KoinComponent {

    /**
     * Checks the state of a specific permission.
     *
     * @param permission The permission to check.
     * @return An ApiResult containing the state of the permission.
     */
    override fun checkPermission(permission: Permission): ApiResult<PermissionState> = ApiResult {
        getPermissionService(permission).getPermissionState()
    }

    /**
     * Requests a specific permission. This function is a suspending function,
     * meaning it can be paused and resumed at later times without blocking a thread.
     *
     * @param permission The permission to request.
     * @return An ApiResult indicating whether the permission was successfully requested.
     */
    override suspend fun providePermission(permission: Permission): Flow<ApiResult<Unit>> =
        getPermissionService(permission).providePermission()

    /**
     * Opens the settings page for a specific permission.
     *
     * @param permission The permission whose settings page should be opened.
     * @return An ApiResult indicating whether the settings page was successfully opened.
     */
    override fun openSettingPage(permission: Permission): ApiResult<Unit> = ApiResult {
        getPermissionService(permission).openSettingPage()
    }
}
