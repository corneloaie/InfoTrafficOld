package core.permissions.camera

import android.Manifest
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.askPermission
import core.permissions.util.checkPermissions
import core.permissions.util.openAppSettingsPage
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.permission_denied_error
import io.github.aakira.napier.Napier
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.ApiResult.Loading


internal class CameraPermissionService(
    private val context: Context,
    private val activity: Lazy<ComponentActivity>,
) : PermissionsService {
    override fun getPermissionState(): PermissionState =
        checkPermissions(context, activity, listOf(Manifest.permission.CAMERA))


    @OptIn(ExperimentalResourceApi::class)
    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(Loading)
        val errorMessage = getString(Res.string.permission_denied_error)
        val activityResultLauncher = activity.value.activityResultRegistry.register(
            REGISTRY_KEY,
            ActivityResultContracts.RequestPermission()
        ) { result ->
            if (result) {
                trySend(ApiResult.Success(Unit))
            } else {
                trySend(ApiResult.Error(Exception(errorMessage)))
            }
        }

        activityResultLauncher.askPermission(Manifest.permission.CAMERA) {
            trySend(ApiResult.Error(Exception(it)))
        }

        awaitClose { activityResultLauncher.unregister() }
    }

    override fun openSettingPage() {
        context.openAppSettingsPage(Permission.CAMERA)
    }

    companion object {
        private const val REGISTRY_KEY = "Provide Camera Permission"
    }
}
