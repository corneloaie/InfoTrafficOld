package core.permissions.domain

import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow

internal interface PermissionsRepository {
    fun checkPermission(permission: Permission): PermissionState
    fun checkPermissionFlow(permission: Permission): Flow<PermissionState>
    suspend fun providePermission(permission: Permission)
    fun openSettingPage(permission: Permission)

    companion object {
        const val PERMISSION_CHECK_FLOW_FREQUENCY = 1000L
    }
}
