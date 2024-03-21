package addPost.domain

import addPost.domain.model.AddPost
import pro.respawn.apiresult.ApiResult

interface AddPostRepository {
    suspend fun addPost(post: AddPost): ApiResult<Unit>
}
