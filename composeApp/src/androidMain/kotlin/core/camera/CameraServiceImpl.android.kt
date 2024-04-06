package core.camera

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import core.database.InfoTrafficFileProvider
import io.github.aakira.napier.Napier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import pro.respawn.apiresult.ApiResult
import java.io.File

internal class CameraServiceImpl(
    private val context: Context,
    private val activity: Lazy<ComponentActivity>,
) : CameraService {
    override suspend fun takePhoto(): Flow<ApiResult<ByteArray>> = callbackFlow {
        send(ApiResult.Loading)

        val uri = InfoTrafficFileProvider.getUriForFile(context)

        val activityResultLauncher = activity.value.activityResultRegistry.register(
            REGISTRY_KEY,
            ActivityResultContracts.TakePicture()
        ) { success ->
            if (success) {
                val result = context.contentResolver.openInputStream(uri)?.readBytes()
                result?.let {
                    trySend(ApiResult.Success(result))
                } ?: {
                    trySend(ApiResult.Error(Exception()))
                }
            } else {
                trySend(ApiResult.Error(Exception()))
            }
        }

        activityResultLauncher.launch(uri)

        awaitClose { activityResultLauncher.unregister() }
    }.flowOn(Dispatchers.IO)

    companion object {
        private const val REGISTRY_KEY = "Launch Camera Intent"
    }

}