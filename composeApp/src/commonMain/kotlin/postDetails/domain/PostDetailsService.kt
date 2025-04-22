package postDetails.domain

import androidx.paging.PagingData
import feed.domain.model.Comment
import feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

interface PostDetailsService {
    suspend fun getPost(postId: String): ApiResult<Post>
    suspend fun like(postId: String): ApiResult<Unit>
    suspend fun getLikes(): ApiResult<List<String>>
    suspend fun comment(postId: String, text: String): ApiResult<Unit>
    suspend fun getComments(postId: String, pageSize: Int, first: Int): ApiResult<List<Comment>>
}