package addPost.data

import addPost.domain.AddPostRepository
import addPost.domain.AddPostService
import addPost.domain.model.AddPost
import pro.respawn.apiresult.ApiResult

class AddPostRepositoryImpl(private val api: AddPostService) : AddPostRepository {
    override suspend fun addPost(post: AddPost): ApiResult<Unit> =
        api.addPost(post = post)
}
