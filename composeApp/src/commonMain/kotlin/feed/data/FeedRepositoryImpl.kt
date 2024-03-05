package feed.data

import core.presentation.util.computeTimeElapsed
import feed.domain.FeedRepository
import feed.domain.FeedService
import feed.domain.model.Post
import kotlinx.datetime.Clock
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.flatMap
import pro.respawn.apiresult.map

class FeedRepositoryImpl(
    private val api: FeedService
) : FeedRepository {
    override suspend fun getPosts(): ApiResult<List<Post>> =
        api.getPosts()

    override suspend fun like(postId: String): ApiResult<Unit> =
        api.like(postId)

    override suspend fun getLikes(): ApiResult<List<String>> =
        api.getLikes()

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
