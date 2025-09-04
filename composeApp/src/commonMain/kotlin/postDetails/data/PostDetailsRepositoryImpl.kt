package postDetails.data

import core.presentation.util.computeTimeElapsed
import core.share.ShareService
import feed.domain.model.Comment
import feed.domain.model.Post
import kotlin.time.Clock
import postDetails.domain.PostDetailsRepository
import postDetails.domain.PostDetailsService
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.flatMap
import pro.respawn.apiresult.map
import kotlin.time.ExperimentalTime

class PostDetailsRepositoryImpl(
    private val api: PostDetailsService,
    private val shareService: ShareService,
) : PostDetailsRepository {
    @OptIn(ExperimentalTime::class)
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

    override suspend fun getComments(postId: String, pageSize: Int, first: Int): ApiResult<List<Comment>> =
        api.getComments(postId = postId, pageSize = pageSize, first = first)

}
