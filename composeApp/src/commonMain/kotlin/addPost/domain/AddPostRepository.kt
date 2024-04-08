package addPost.domain

import addPost.domain.model.AddPost
import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

interface AddPostRepository {
    suspend fun addPost(post: AddPost): ApiResult<Unit>
    suspend fun askCameraPermission(): Flow<ApiResult<Unit>>
    suspend fun askGalleryPermission(): Flow<ApiResult<Unit>>
    suspend fun checkCameraPermission(): ApiResult<PermissionState>
    suspend fun checkGalleryPermission(): ApiResult<PermissionState>
    suspend fun takePhoto(): Flow<ApiResult<ByteArray>>
    suspend fun openGallery(): Flow<ApiResult<ByteArray>>
}
