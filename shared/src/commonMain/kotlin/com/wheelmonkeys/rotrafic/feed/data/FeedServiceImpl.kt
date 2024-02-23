package com.wheelmonkeys.rotrafic.feed.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.wheelmonkeys.rotrafic.core.database.USER_TOKEN
import com.wheelmonkeys.rotrafic.core.database.extractJWT
import com.wheelmonkeys.rotrafic.core.network.HttpRoutes
import com.wheelmonkeys.rotrafic.feed.domain.FeedService
import com.wheelmonkeys.rotrafic.feed.domain.model.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import pro.respawn.apiresult.ApiResult

class FeedServiceImpl(
    private val client: HttpClient,
    private val dataStore: DataStore<Preferences>
) : FeedService {
    override suspend fun getPosts(): ApiResult<List<Post>> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            val response = client.get {
                url(HttpRoutes.FEED)
                contentType(ContentType.Application.Json)
                bearerAuth(token ?: throw Exception("User not logged in"))
            }
            when (response.status.value) {
                200 -> response.body<List<Post>>()
                else -> throw Exception("Error fetching feed")
            }
        }

    override suspend fun like(postId: String): ApiResult<Unit> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            val response = client.post {
                url(HttpRoutes.LIKE.replace("{postId}", postId))
                contentType(ContentType.Application.Json)
                bearerAuth(token ?: throw Exception("User not logged in"))
            }
            when (response.status.value) {
                200 -> Unit
                else -> throw Exception("Error liking post")
            }
        }

    override suspend fun getLikes(): ApiResult<List<String>> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            token?.let {
                val response = client.get {
                    url(HttpRoutes.LIKES.replace("{userId}", it.extractJWT().userId))
                    contentType(ContentType.Application.Json)
                    bearerAuth(it)
                }
                when (response.status.value) {
                    200 -> response.body<List<String>>()
                    else -> throw Exception("Error fetching likes")
                }
            } ?: throw Exception("User not logged in")
        }
}