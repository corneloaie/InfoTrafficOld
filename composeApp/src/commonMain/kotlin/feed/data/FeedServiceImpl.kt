package feed.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import core.database.USER_TOKEN
import core.database.extractJWT
import core.network.HttpRoutes
import feed.domain.FeedService
import feed.domain.model.Post
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.error_fetching_likes
import infotraffic.composeapp.generated.resources.user_not_logged_in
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
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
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

    @OptIn(ExperimentalResourceApi::class)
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
                    else -> throw Exception(getString(Res.string.error_fetching_likes))
                }
            } ?: throw Exception(getString(Res.string.user_not_logged_in))
        }
}