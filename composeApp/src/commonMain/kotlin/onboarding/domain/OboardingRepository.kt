package onboarding.domain

import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface OnboardingRepository {
    suspend fun askLocationPermission(): Flow<ApiResult<Unit>>
    suspend fun checkLocationPermission(): ApiResult<PermissionState>
    suspend fun askPushNotificationsPermission(): Flow<ApiResult<Unit>>
}
