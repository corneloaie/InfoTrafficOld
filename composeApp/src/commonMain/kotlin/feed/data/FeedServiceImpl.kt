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
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult

/**
 * `FeedServiceImpl` is a class that implements the `FeedService` interface.
 * It is responsible for managing the data operations related to user's feed in the application.
 *
 * @param client The HTTP client used to send requests to the server.
 * @param dataStore The data store used to access the application's preferences, specifically the user token.
 *
 * The following operations are provided by this service:
 * - Fetching posts: This is done by sending a GET request to the server using the provided HTTP client. The server's response is then parsed into a list of Posts.
 * - Liking posts: This is achieved by sending a POST request to the server indicating the id of the post to be liked.
 * - Fetching liked posts: This operation fetches a list of posts that the current user has liked.
 *
 * Each of these operations requires the user to be logged in, as verified by the existence of a user token in the app's data store.
 **/
class FeedServiceImpl(
    private val client: HttpClient,
    private val dataStore: DataStore<Preferences>
) : FeedService {
    /**
     * This suspend function `getPosts` is responsible for performing a network request to fetch a list of posts.
     * This function wraps the network request in an `ApiResult` context, thus returning an `ApiResult` with the embedded server response.
     *
     * Inside the function block:
     * - It retrieves the user session token, stored in the application's data store. If no token is found throws exception.
     * - Constructs a GET request, setting the request URL to `HttpRoutes.FEED`, the content type to `Application.Json`,
     *   and attaching the user's session token as a 'Bearer' authentication token.
     * - Inspects the response status code. If status code equals 200 (OK), it maps the response body to a `List` of `Post`s,
     *   otherwise an exception with the message "Error fetching feed" is thrown.
     **/
    override suspend fun getPosts(
        pageNumber: Int,
        pageSize: Int
    ): ApiResult<List<Post>> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            val response = client.get {
                url(HttpRoutes.FEED)
                contentType(ContentType.Application.Json)
                bearerAuth(token ?: throw Exception("User not logged in"))
                parameter("pageNumber", pageNumber)
                parameter("pageSize", pageSize)
            }
            when (response.status.value) {
                200 -> response.body<List<Post>>()
                else -> throw Exception("Error fetching feed")
            }
        }

    /**
     * `like` is a suspend function that returns an `ApiResult` of `Unit`.
     * This function is responsible for liking a post for the authenticated user.
     *
     * First, `like` fetches the user token from `dataStore`. If no user token is found, an exception is thrown with the message indicating that the user is not logged in.
     *
     * If a user token is found, a POST request is sent to the server with the user's token added in the request header. The request URL is built by replacing "{postId}" in `HttpRoutes.LIKE` with the id of the post to be liked.
     *
     * If the server response status is 200, the function simply returns a `Unit`. For any other status value, an exception is thrown with the message indicating an error in liking the post.
     **/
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

    /**
     * `getLikes` is a suspend function that returns an `ApiResult` of a `List` of `String`s.
     * This function retrieves the list of liked posts of the authenticated user.
     *
     * It begins by fetching the user token from `dataStore`. If no user token is found, an exception is thrown with a message indicating that the user is not logged in.
     *
     * If a user token is found, a GET request is sent to the server with the user's token added in the request header. The requested URL is built by replacing "{userId}" in `HttpRoutes.LIKES` with the user's id.
     *
     * If the server response status is 200, the response body, which should contain a `List` of `String`s representing the liked posts, is returned.
     * For any other status value, an exception is thrown with an error message indicating that there was an issue fetching likes.
     **/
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
