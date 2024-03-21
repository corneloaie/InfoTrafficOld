package core.permissions.domain

import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface PermissionsService {
    fun getPermissionState(): PermissionState
    suspend fun providePermission(): Flow<ApiResult<Unit>>
    fun openSettingPage()

}