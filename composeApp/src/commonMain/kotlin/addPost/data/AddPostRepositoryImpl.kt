package addPost.data

import addPost.domain.AddPostRepository
import addPost.domain.AddPostService
import addPost.domain.model.AddPost
import core.camera.CameraService
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsRepository
import kotlinx.coroutines.flow.Flow
import pro.respawn.apiresult.ApiResult

class AddPostRepositoryImpl(
    private val api: AddPostService,
    private val permissionsRepository: PermissionsRepository,
    private val cameraService: CameraService
) : AddPostRepository {
    override suspend fun addPost(post: AddPost): ApiResult<Unit> =
        api.addPost(post = post)

    override suspend fun askCameraPermission(): Flow<ApiResult<Unit>> =
        permissionsRepository.askPermission(Permission.CAMERA)


    override suspend fun checkCameraPermission(): ApiResult<PermissionState> =
        permissionsRepository.checkPermission(Permission.CAMERA)

    override suspend fun takePhoto(): Flow<ApiResult<ByteArray>> =
        cameraService.takePhoto()

}
