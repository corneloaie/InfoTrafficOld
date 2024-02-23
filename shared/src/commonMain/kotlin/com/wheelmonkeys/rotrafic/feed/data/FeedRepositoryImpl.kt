package com.wheelmonkeys.rotrafic.feed.data

import com.wheelmonkeys.rotrafic.feed.domain.FeedRepository
import com.wheelmonkeys.rotrafic.feed.domain.FeedService
import com.wheelmonkeys.rotrafic.feed.domain.model.Post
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
                    post.copy(isLiked = likes.contains(post.id))
                }
            }
        }
    }
}
