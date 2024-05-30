package onboarding.data

import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsRepository
import kotlinx.coroutines.flow.Flow
import onboarding.domain.OnboardingRepository
import pro.respawn.apiresult.ApiResult

class OnboardingRepositoryImpl(
    private val permissionsRepository: PermissionsRepository
) : OnboardingRepository {
    override suspend fun askLocationPermission() =
        permissionsRepository.askPermission(Permission.LOCATION_FOREGROUND)


    override suspend fun checkLocationPermission(): ApiResult<PermissionState> =
        permissionsRepository.checkPermission(Permission.LOCATION_FOREGROUND)

    override suspend fun askPushNotificationsPermission(): Flow<ApiResult<Unit>> =
        permissionsRepository.askPermission(Permission.PUSH_NOTIFICATIONS)
}
