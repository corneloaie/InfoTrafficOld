package core.permissions.location

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openNSUrl
import platform.CoreLocation.CLLocationManager

internal class LocationServicePermissionService : PermissionsService {
    private val locationManager = CLLocationManager()

    override fun getPermissionState(): PermissionState {
        return if (locationManager.locationServicesEnabled())
            PermissionState.GRANTED else PermissionState.DENIED
    }

    override suspend fun providePermission() {
        openSettingPage()
    }

    override fun openSettingPage() {
        openNSUrl("App-Prefs:Privacy&path=LOCATION")
    }
}
