package core.permissions.location

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
import io.github.aakira.napier.Napier
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import platform.CoreLocation.CLLocationManager
import platform.CoreLocation.CLLocationManagerDelegateProtocol
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedAlways
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedWhenInUse
import platform.CoreLocation.kCLAuthorizationStatusDenied
import platform.CoreLocation.kCLAuthorizationStatusNotDetermined
import platform.CoreLocation.kCLAuthorizationStatusRestricted
import platform.darwin.NSObject
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.ApiResult.Loading

internal class LocationForegroundPermissionServiceImpl : PermissionsService {
    private val locationManager = CLLocationManager()
    private val delegate = LocationPermissionDelegate()

    override fun getPermissionState(): PermissionState =
        when (locationManager.authorizationStatus()) {
            kCLAuthorizationStatusAuthorizedAlways,
            kCLAuthorizationStatusAuthorizedWhenInUse -> PermissionState.GRANTED

            kCLAuthorizationStatusNotDetermined -> PermissionState.NOT_DETERMINED
            kCLAuthorizationStatusDenied, kCLAuthorizationStatusRestricted -> PermissionState.DENIED
            else -> PermissionState.NOT_DETERMINED
        }


    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(Loading)
        locationManager.requestWhenInUseAuthorization()
        delegate.onLocationPermissionChanged = { result ->
            trySend(result)
        }

        locationManager.delegate = delegate

        awaitClose { locationManager.delegate = null }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }
}

private class LocationPermissionDelegate : NSObject(), CLLocationManagerDelegateProtocol {
    var onLocationPermissionChanged: ((ApiResult<Unit>) -> Unit)? = null

    override fun locationManagerDidChangeAuthorization(manager: CLLocationManager) {
        when (manager.authorizationStatus) {
            kCLAuthorizationStatusAuthorizedAlways,
            kCLAuthorizationStatusAuthorizedWhenInUse -> {
                onLocationPermissionChanged?.invoke(ApiResult.Success(Unit))
            }

            kCLAuthorizationStatusNotDetermined -> {
                /* Do nothing */
            }

            else -> {
                onLocationPermissionChanged?.invoke(ApiResult.Error(Exception("Location permission denied")))
            }
        }
    }
}
