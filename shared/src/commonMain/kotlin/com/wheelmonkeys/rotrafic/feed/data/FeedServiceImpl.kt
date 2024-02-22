package com.wheelmonkeys.rotrafic.feed.data

import com.wheelmonkeys.rotrafic.core.network.HttpRoutes
import com.wheelmonkeys.rotrafic.feed.domain.FeedService
import com.wheelmonkeys.rotrafic.feed.domain.model.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import pro.respawn.apiresult.ApiResult

class FeedServiceImpl(private val client: HttpClient) : FeedService {
    override suspend fun getPosts(): ApiResult<List<Post>> =
        ApiResult {
            val response = client.get {
                url(HttpRoutes.FEED)
                contentType(ContentType.Application.Json)
            }
            when (response.status.value) {
                200 -> response.body<List<Post>>()
                else -> throw Exception("Error fetching feed")
            }
        }

    override suspend fun like(postId: String): ApiResult<Unit> =
        ApiResult {
            val response = client.post {
                url(HttpRoutes.LIKE)
                parameter("postId", postId)
            }
            when (response.status.value) {
                200 -> Unit
                else -> throw Exception("Error liking post")
            }
        }

    override suspend fun getLikes(userId: String): ApiResult<List<String>> =
        ApiResult {
            val response = client.get {
                url(HttpRoutes.LIKES)
                parameter("userId", userId)
            }
            when (response.status.value) {
                200 -> response.body<List<String>>()
                else -> throw Exception("Error fetching likes")
            }
        }
}