package core.permissions.location

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openNSUrl
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import platform.CoreLocation.CLLocationManager
import pro.respawn.apiresult.ApiResult

internal class LocationServicePermissionService : PermissionsService {
    private val locationManager = CLLocationManager()

    override fun getPermissionState(): PermissionState {
        return if (locationManager.locationServicesEnabled())
            PermissionState.GRANTED else PermissionState.DENIED
    }

    override suspend fun providePermission(): Flow<ApiResult<Unit>> = flow {
        openSettingPage()
    }

    override fun openSettingPage() {
        openNSUrl("App-Prefs:Privacy&path=LOCATION")
    }
}
