package com.wheelmonkeys.rotrafic.feed.domain

import com.wheelmonkeys.rotrafic.feed.domain.model.Post
import pro.respawn.apiresult.ApiResult

interface FeedRepository {
    suspend fun getPosts(): ApiResult<List<Post>>
    suspend fun like(postId: String): ApiResult<Unit>
    suspend fun getLikes(): ApiResult<List<String>>
    suspend fun getFeed(): ApiResult<List<Post>>
}