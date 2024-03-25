package core.permissions.location

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.checkPermissions
import core.permissions.util.openAppSettingsPage
import core.permissions.util.providePermissions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.ApiResult.Loading

internal val fineLocationPermissions: List<String> =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        )
    } else {
        listOf(Manifest.permission.ACCESS_FINE_LOCATION)
    }

internal class LocationForegroundPermissionService(
    private val context: Context,
    private val activity: Lazy<ComponentActivity>,
) : PermissionsService {
    override fun getPermissionState(): PermissionState =
        checkPermissions(context, activity, fineLocationPermissions)


    override suspend fun providePermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(Loading)
        val activityResultLauncher = activity.value.activityResultRegistry.register(
            REGISTRY_KEY,
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            if (permissions.values.all { it }) {
                trySendBlocking(ApiResult.Success(Unit))
            } else {
                trySendBlocking(ApiResult.Error(Exception("Permission denied")))
            }
        }

        activityResultLauncher.providePermissions(fineLocationPermissions) {
            trySendBlocking(ApiResult.Error(Exception(it)))
        }

        awaitClose { activityResultLauncher.unregister() }
    }


    override fun openSettingPage() {
        context.openAppSettingsPage(Permission.LOCATION_FOREGROUND)
    }

    companion object {
        private const val REGISTRY_KEY = "Provide Location Permission"
    }
}
