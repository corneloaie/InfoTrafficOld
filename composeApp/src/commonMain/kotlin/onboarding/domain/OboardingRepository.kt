package onboarding.domain

import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface OnboardingRepository {
    suspend fun requestLocationPermission(): Flow<ApiResult<Unit>>
    suspend fun checkLocationPermission(): ApiResult<PermissionState>
}