package core.permissions.gallery

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.askPermissions
import core.permissions.util.checkPermissions
import core.permissions.util.openAppSettingsPage
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.permission_denied_error
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult

private val galleryPermissions: List<String> = when {
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> listOf(
        Manifest.permission.READ_MEDIA_IMAGES
    )
    else -> listOf(Manifest.permission.READ_EXTERNAL_STORAGE)
}


internal class GalleryPermissionServiceImpl(
    private val context: Context,
    private val activity: Lazy<ComponentActivity>,
) : PermissionsService {
    override fun getPermissionState(): PermissionState =
        checkPermissions(context, activity, galleryPermissions)

    @OptIn(ExperimentalResourceApi::class)
    override suspend fun askPermission(): Flow<ApiResult<Unit>> = callbackFlow {
        send(ApiResult.Loading)
        val errorMessage = getString(Res.string.permission_denied_error)
        val activityResultLauncher = activity.value.activityResultRegistry.register(
            REGISTRY_KEY,
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            if (permissions.values.all { it }) {
                trySend(ApiResult.Success(Unit))
            } else {
                trySend(ApiResult.Error(Exception(errorMessage)))
            }
        }

        activityResultLauncher.askPermissions(galleryPermissions) {
            trySend(ApiResult.Error(Exception(it)))
        }

        awaitClose { activityResultLauncher.unregister() }
    }

    override fun openSettingPage() {
        context.openAppSettingsPage(Permission.GALLERY)
    }

    companion object {
        private const val REGISTRY_KEY = "Provide Gallery Permission"
    }
}
