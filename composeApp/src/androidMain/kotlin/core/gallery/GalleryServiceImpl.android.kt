package core.gallery

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import pro.respawn.apiresult.ApiResult

internal class GalleryServiceImpl(
    private val context: Context,
    private val activity: Lazy<ComponentActivity>,
) : GalleryService {
    override suspend fun selectImage(): Flow<ApiResult<ByteArray>> = callbackFlow {
        send(ApiResult.Loading)

        val activityResultLauncher = activity.value.activityResultRegistry.register(
            REGISTRY_KEY,
            ActivityResultContracts.PickVisualMedia()
        ) { uri ->
            uri?.let {
                val result = context.contentResolver.openInputStream(uri)?.readBytes()
                result?.let {
                    trySend(ApiResult.Success(result))
                } ?: {
                    trySend(ApiResult.Error(Exception()))
                }
            } ?: {
                trySend(ApiResult.Error(Exception()))
            }
        }
        activityResultLauncher.launch(PickVisualMediaRequest(mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly))

        awaitClose { activityResultLauncher.unregister() }
    }
    companion object {
        private const val REGISTRY_KEY = "Launch Gallery Intent"
    }
}
