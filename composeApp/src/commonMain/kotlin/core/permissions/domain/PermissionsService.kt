package core.permissions.domain

import core.permissions.data.model.PermissionState

interface PermissionsService {
    fun getPermissionState(): PermissionState
    suspend fun providePermission()
    fun openSettingPage()

}