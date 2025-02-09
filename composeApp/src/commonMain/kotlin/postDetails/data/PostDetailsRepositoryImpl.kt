package postDetails.data

import androidx.paging.PagingData
import core.presentation.util.computeTimeElapsed
import core.share.ShareService
import feed.domain.model.Comment
import feed.domain.model.Post
import kotlinx.datetime.Clock
import postDetails.domain.PostDetailsRepository
import postDetails.domain.PostDetailsService
import pro.respawn.apiresult.*

class PostDetailsRepositoryImpl(
    private val api: PostDetailsService,
    private val shareService: ShareService,
) : PostDetailsRepository {
    override suspend fun getPost(postId: String): ApiResult<Post> {
        val postResult = api.getPost(postId = postId)
        val likesResult = api.getLikes()
        return postResult.flatMap { post ->
            likesResult.map { likes ->
                post.copy(isLiked = likes.contains(post.id), createAtDisplay = post.createdAt?.let {
                    computeTimeElapsed(
                        Clock.System.now().toEpochMilliseconds(),
                        it
                    )
                })
            }
        }
    }

    override suspend fun like(postId: String): ApiResult<Unit> =
        api.like(postId)

    override suspend fun sharePost(postId: String): ApiResult<Unit> =
        shareService.sharePost(postId)

    override suspend fun comment(postId: String, text: String): ApiResult<Unit> =
        api.comment(postId, text)

    override suspend fun getComments(postId: String): ApiResult<PagingData<Comment>> =
        api.getComments(postId)
}
