package core.permissions.location

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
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
    private var locationManager = CLLocationManager()

    override fun getPermissionState(): PermissionState =
        when (locationManager.authorizationStatus()) {
            kCLAuthorizationStatusAuthorizedAlways,
            kCLAuthorizationStatusAuthorizedWhenInUse,
            kCLAuthorizationStatusRestricted -> PermissionState.GRANTED

            kCLAuthorizationStatusNotDetermined -> PermissionState.NOT_DETERMINED
            kCLAuthorizationStatusDenied -> PermissionState.DENIED
            else -> PermissionState.NOT_DETERMINED
        }


    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(Loading)
        locationManager.requestWhenInUseAuthorization()
        locationManager.delegate = object : NSObject(), CLLocationManagerDelegateProtocol {

            override fun locationManagerDidChangeAuthorization(manager: CLLocationManager) {
                when (manager.authorizationStatus) {
                    4 -> {
                        trySend(ApiResult.Success(Unit))
                    }

                    else -> {
                        // TODO change with localized string
                        trySend(ApiResult.Error(Exception("Location permission denied")))
                    }
                }
            }
        }

        awaitClose { locationManager.delegate = null }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }
}
