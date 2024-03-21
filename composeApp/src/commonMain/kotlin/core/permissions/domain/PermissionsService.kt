package core.permissions.domain

import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

/**
 * This is the primary interface for interacting with the permissions within the application.
 *
 * The `PermissionsService` interface exposes three main functions:
 *      1. getPermissionState - which returns the current state of an application's permissions
 *      2. providePermission - a suspend function that starts the process of providing the permissions
 *         for the application and returns a Flow of ApiResult.
 *         The uniqueness of the method is in its sequential and continuous delivery of results.
 *      3. openSettingPage - this function is used to open the settings page of the application
 *         for cases where the user needs to manually modify permissions.
 */
interface PermissionsService {
    fun getPermissionState(): PermissionState
    suspend fun providePermission(): Flow<ApiResult<Unit>>
    fun openSettingPage()
}
