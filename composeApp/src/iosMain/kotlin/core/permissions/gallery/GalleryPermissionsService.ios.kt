package core.permissions.gallery

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import platform.Photos.PHAuthorizationStatusAuthorized
import platform.Photos.PHAuthorizationStatusDenied
import platform.Photos.PHAuthorizationStatusNotDetermined
import platform.Photos.PHAuthorizationStatusRestricted
import platform.Photos.PHPhotoLibrary
import pro.respawn.apiresult.ApiResult

internal class GalleryPermissionServiceImpl : PermissionsService {
    override fun getPermissionState(): PermissionState =
        when (PHPhotoLibrary.authorizationStatus()) {
            PHAuthorizationStatusAuthorized -> PermissionState.GRANTED
            PHAuthorizationStatusNotDetermined -> PermissionState.NOT_DETERMINED
            PHAuthorizationStatusDenied, PHAuthorizationStatusRestricted -> PermissionState.DENIED
            else -> PermissionState.NOT_DETERMINED
        }


    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(ApiResult.Loading())
        PHPhotoLibrary.requestAuthorization { status ->
            if (status == PHAuthorizationStatusAuthorized) {
                trySend(ApiResult.Success(Unit))
            } else {
                // TODO change with localized string
                trySend(ApiResult.Error(Exception("Gallery permission denied")))
            }
        }

        awaitClose { /* Do nothing */ }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }
}
