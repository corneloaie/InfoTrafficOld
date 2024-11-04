package core.permissions.notifications

import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openAppSettingsPage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNAuthorizationStatusAuthorized
import platform.UserNotifications.UNAuthorizationStatusDenied
import platform.UserNotifications.UNAuthorizationStatusProvisional
import platform.UserNotifications.UNUserNotificationCenter
import pro.respawn.apiresult.ApiResult

internal class NotificationsPermissionServiceImpl : PermissionsService {

    private val notificationCenter = UNUserNotificationCenter.currentNotificationCenter()
    override fun getPermissionState(): PermissionState {
        var permissionState: PermissionState = PermissionState.NOT_DETERMINED
        notificationCenter.getNotificationSettingsWithCompletionHandler { settings ->
            permissionState = when (settings?.authorizationStatus) {
                UNAuthorizationStatusAuthorized, UNAuthorizationStatusProvisional -> PermissionState.GRANTED
                UNAuthorizationStatusDenied -> PermissionState.DENIED
                else -> PermissionState.NOT_DETERMINED
            }
        }
        return permissionState
    }


    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(ApiResult.Loading())
        notificationCenter.requestAuthorizationWithOptions(
            UNAuthorizationOptionAlert or UNAuthorizationOptionBadge or UNAuthorizationOptionSound
        ) { granted, error ->
            if (granted) {
                trySend(ApiResult.Success(Unit))
            } else {
                trySend(ApiResult.Error(Exception("Notification permission denied")))
            }
        }
        awaitClose { /* Do nothing */ }
    }

    override fun openSettingPage() {
        openAppSettingsPage()
    }
}
