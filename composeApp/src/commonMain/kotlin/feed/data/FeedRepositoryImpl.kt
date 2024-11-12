package feed.data

import core.presentation.util.computeTimeElapsed
import core.share.ShareService
import feed.domain.FeedRepository
import feed.domain.FeedService
import feed.domain.model.Post
import kotlinx.datetime.Clock
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.flatMap
import pro.respawn.apiresult.map

/**
 * [FeedRepositoryImpl] is an implementation of the [FeedRepository] interface. It is responsible for retrieving and processing feed-related data.
 *
 * @property api a reference to the [FeedService] instance which is responsible for API calls and retrieving raw data.
 *
 * This class provides the following functions:
 * - [getPosts] which retrieves a list of all posts.
 * - [like] which triggers the like functionality on a post with the specified ID.
 * - [getLikes] which retrieves a list of all likes.
 * - [getFeed] which retrieves a list of posts and adjusts the 'isLiked' property of each post based on the user's likes. Additionally,
 * it also computes and sets the 'createAtDisplay' property of each post, which represents the elapsed time since the post was created.
 */
class FeedRepositoryImpl(
    private val api: FeedService,
    private val shareService: ShareService,
) : FeedRepository {
    override suspend fun getPosts(): ApiResult<List<Post>> =
        api.getPosts()

    override suspend fun like(postId: String): ApiResult<Unit> =
        api.like(postId)

    override suspend fun getLikes(): ApiResult<List<String>> =
        api.getLikes()

    override suspend fun sharePost(postId: String): ApiResult<Unit> =
        shareService.sharePost(postId)

    override suspend fun getFeed(): ApiResult<List<Post>> {
        val postsResult = api.getPosts()
        val likesResult = api.getLikes()
        return postsResult.flatMap { posts ->
            likesResult.map { likes ->
                posts.map { post ->
                    post.copy(isLiked = likes.contains(post.id), createAtDisplay = post.createdAt?.let {
                        computeTimeElapsed(
                            Clock.System.now().toEpochMilliseconds(),
                            it
                        )
                    })
                }
            }
        }
    }
}
