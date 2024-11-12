package feed.domain

import feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

/**
 * `FeedRepository` is an interface that declares functions for accessing post and likes data within the feed domain.
 * Here's a brief overview of the primary methods:
 *
 * - `getPosts()`: This method is suspending, indicating it might perform a long-running operation, for instance,
 * a network request. This returns an `ApiResult` that wraps a list of `Post` objects.
 *
 * - `like(postId: String)`: A suspending function that is expected to perform 'like' operation on a post.
 * The postId parameter takes the ID of the post. It returns an `ApiResult` wrapping a `Unit`.
 *
 * - `getLikes()`: A suspending function that gets the 'likes' data. It returns an `ApiResult` wrapping a list of `String`.
 *
 * - `getFeed()`: A suspending function that gets the feed data. It returns an `ApiResult` that wraps a list of `Post` objects.
 */

interface FeedRepository {
    suspend fun getPosts(): ApiResult<List<Post>>
    suspend fun like(postId: String): ApiResult<Unit>
    suspend fun getLikes(): ApiResult<List<String>>
    suspend fun getFeed(): ApiResult<List<Post>>
    suspend fun sharePost(postId: String): ApiResult<Unit>
}
