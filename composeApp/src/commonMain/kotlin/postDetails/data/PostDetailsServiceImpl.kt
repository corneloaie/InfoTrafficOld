package postDetails.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.paging.PagingData
import core.database.USER_TOKEN
import core.database.extractJWT
import core.network.HttpRoutes
import feed.domain.model.Comment
import feed.domain.model.Post
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.error_fetching_likes
import infotraffic.composeapp.generated.resources.user_not_logged_in
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.jetbrains.compose.resources.getString
import postDetails.data.model.CommentContent
import postDetails.domain.PostDetailsService
import pro.respawn.apiresult.ApiResult

class PostDetailsServiceImpl(
    private val client: HttpClient,
    private val dataStore: DataStore<Preferences>
) : PostDetailsService {
    override suspend fun getPost(postId: String): ApiResult<Post> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            val response = client.get {
                url(HttpRoutes.POST.replace("{postId}", postId))
                contentType(ContentType.Application.Json)
                bearerAuth(token ?: throw Exception("User not logged in"))
            }
            when (response.status.value) {
                200 -> response.body<Post>()
                else -> throw Exception("Error fetching post")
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
                    else -> throw Exception(getString(Res.string.error_fetching_likes))
                }
            } ?: throw Exception(getString(Res.string.user_not_logged_in))
        }

    override suspend fun comment(postId: String, text: String): ApiResult<Unit> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            token?.let {
                val response = client.put {
                    url(HttpRoutes.COMMENT.replace("{postId}", postId))
                    contentType(ContentType.Application.Json)
                    bearerAuth(it)
                    setBody(CommentContent(text))
                }

                when (response.status.value) {
                    200 -> response.body<Unit>()
                    else -> throw Exception("Error commenting")
                }
            } ?: throw Exception(getString(Res.string.user_not_logged_in))
        }

    override suspend fun getComments(postId: String, pageSize: Int, first: Int): ApiResult<List<Comment>> = ApiResult {
        val token = dataStore.data.map { preferences ->
            preferences[USER_TOKEN]
        }.first()
        token?.let {
            val response = client.get {
                url(HttpRoutes.COMMENTS.replace("{postId}", postId))
                contentType(ContentType.Application.Json)
                bearerAuth(it)
                parameter("Rows", pageSize)
                parameter("First", first)
            }
            when (response.status.value) {
                200 -> response.body<List<Comment>>()
                else -> throw Exception("Error fetching comments")
            }
        } ?: throw Exception(getString(Res.string.user_not_logged_in))
    }
}