package core.gallery

import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface GalleryService {
    suspend fun selectImage(): Flow<ApiResult<ByteArray>>
}
