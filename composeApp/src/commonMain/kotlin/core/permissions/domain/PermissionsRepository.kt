package core.permissions.domain

import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

/**
 * Interface for managing permissions.
 */
interface PermissionsRepository {

    /**
     * Checks the state of a specific permission.
     *
     * @param permission The permission to check.
     * @return An ApiResult containing the state of the permission.
     */
    fun checkPermission(permission: Permission): ApiResult<PermissionState>

    /**
     * Requests a specific permission. This function is a suspending function,
     * meaning it can be paused and resumed at later times without blocking a thread.
     *
     * @param permission The permission to request.
     * @return An ApiResult indicating whether the permission was successfully requested.
     */
    suspend fun providePermission(permission: Permission): Flow<ApiResult<Unit>>

    /**
     * Opens the settings page for a specific permission.
     *
     * @param permission The permission whose settings page should be opened.
     * @return An ApiResult indicating whether the settings page was successfully opened.
     */
    fun openSettingPage(permission: Permission): ApiResult<Unit>

    companion object {
        /**
         * The frequency at which permission checks should be performed, in milliseconds.
         */
        const val PERMISSION_CHECK_FLOW_FREQUENCY = 1000L
    }
}
