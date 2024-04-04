package core.permissions.camera

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import platform.AVFoundation.*
import pro.respawn.apiresult.ApiResult


internal class CameraPermissionServiceImpl : PermissionsService {
    override fun getPermissionState(): PermissionState =
        when (AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)) {
            AVAuthorizationStatusAuthorized -> PermissionState.GRANTED
            AVAuthorizationStatusNotDetermined -> PermissionState.NOT_DETERMINED
            AVAuthorizationStatusDenied, AVAuthorizationStatusRestricted -> PermissionState.DENIED
            else -> PermissionState.NOT_DETERMINED
        }


    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(ApiResult.Loading)
        AVCaptureDevice.Companion.requestAccessForMediaType(AVMediaTypeVideo) { isGranted ->
            if (isGranted) {
                trySend(ApiResult.Success(Unit))
            } else {
                // TODO change with localized string
                trySend(ApiResult.Error(Exception("Location permission denied")))
            }

        }

        awaitClose { /* Do nothing */ }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }

}

