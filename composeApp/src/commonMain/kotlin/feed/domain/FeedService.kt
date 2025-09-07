package feed.domain

import feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

/**
 * The `FeedService` interface defines the main structure of the Feed service in Kotlin.
 * Implementation of this interface would predominantly interact with feed related data and actions.
 *
 * Three abstract methods are defined:
 * 1. `getPosts`: This method is intended to retrieve all posts. It's a suspend function,
 * indicating it's designed to be used in coroutine context.
 * It returns a `ApiResult` object which wraps a list of `Post` instances.
 *
 * 2. `like`: This method is used to like a specific post. The post is identified by a string ID (`postId`).
 * Similar to `getPosts`, it's a suspend function as well, confirming its suitability for use in coroutines.
 * It returns an `ApiResult` object wrapping a `Unit`.
 *
 * 3. `getLikes`: This method is used to retrieve all likes. Like the above two, it's also a suspend function,
 * accentuating its intention for use in coroutine contexts.
 * It returns an `ApiResult` object containing a list of strings.
 */

interface FeedService {
    suspend fun getPosts(pageNumber: Int, pageSize: Int): ApiResult<List<Post>>
    suspend fun like(postId: String): ApiResult<Unit>
    suspend fun getLikes(): ApiResult<List<String>>
}
