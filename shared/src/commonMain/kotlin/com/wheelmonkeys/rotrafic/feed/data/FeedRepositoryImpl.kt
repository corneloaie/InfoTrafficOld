package com.wheelmonkeys.rotrafic.feed.data

import com.wheelmonkeys.rotrafic.feed.domain.FeedRepository
import com.wheelmonkeys.rotrafic.feed.domain.FeedService
import com.wheelmonkeys.rotrafic.feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

class FeedRepositoryImpl(
    private val api: FeedService,
) : FeedRepository {
    override suspend fun getPosts(): ApiResult<List<Post>> =
        api.getPosts()

    override suspend fun like(postId: String): ApiResult<Unit> =
        api.like(postId)

    override suspend fun getLikes(userId: String): ApiResult<List<String>> =
        api.getLikes(userId)
}