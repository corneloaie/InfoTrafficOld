package onboarding.data

import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsRepository
import onboarding.domain.OnboardingRepository
import pro.respawn.apiresult.ApiResult

class OnboardingRepositoryImpl(
    private val permissionsRepository: PermissionsRepository
) : OnboardingRepository {
    override suspend fun requestLocationPermission() =
        permissionsRepository.providePermission(Permission.LOCATION_FOREGROUND)


    override suspend fun checkLocationPermission(): ApiResult<PermissionState> =
        permissionsRepository.checkPermission(Permission.LOCATION_FOREGROUND)
}
