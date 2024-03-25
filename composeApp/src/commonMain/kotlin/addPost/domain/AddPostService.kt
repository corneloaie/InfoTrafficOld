package addPost.domain

import addPost.domain.model.AddPost
import pro.respawn.apiresult.ApiResult

interface AddPostService {
    suspend fun addPost(post: AddPost): ApiResult<Unit>
}
