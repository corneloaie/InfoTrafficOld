package core.camera


import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface CameraService {
    suspend fun takePhoto(): Flow<ApiResult<ByteArray>>
}

