package feed.domain

import feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

interface FeedService {
    suspend fun getPosts(): ApiResult<List<Post>>
    suspend fun like(postId: String): ApiResult<Unit>
    suspend fun getLikes(): ApiResult<List<String>>
}