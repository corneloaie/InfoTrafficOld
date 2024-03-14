package core.permissions.location

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
import io.github.aakira.napier.Napier
import platform.CoreLocation.CLLocationManager
import platform.CoreLocation.CLLocationManagerDelegateProtocol
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedAlways
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedWhenInUse
import platform.CoreLocation.kCLAuthorizationStatusDenied
import platform.CoreLocation.kCLAuthorizationStatusNotDetermined
import platform.CoreLocation.kCLAuthorizationStatusRestricted
import platform.darwin.NSObject

internal class LocationForegroundPermissionService : PermissionsService {
    private var locationManager = CLLocationManager()

    override fun getPermissionState(): PermissionState {
        return when (locationManager.authorizationStatus()) {
            kCLAuthorizationStatusAuthorizedAlways,
            kCLAuthorizationStatusAuthorizedWhenInUse,
            kCLAuthorizationStatusRestricted -> PermissionState.GRANTED

            kCLAuthorizationStatusNotDetermined -> PermissionState.NOT_DETERMINED
            kCLAuthorizationStatusDenied -> PermissionState.DENIED
            else -> PermissionState.NOT_DETERMINED
        }
    }

    override suspend fun providePermission() {
        locationManager.requestWhenInUseAuthorization()
        locationManager.delegate = object : NSObject(), CLLocationManagerDelegateProtocol {

            override fun locationManagerDidChangeAuthorization(manager: CLLocationManager) {
                Napier.d { "Location permission status changed to: ${manager.authorizationStatus}" }
            }
        }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }
}
