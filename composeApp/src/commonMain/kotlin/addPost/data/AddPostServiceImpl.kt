package addPost.data

import addPost.domain.AddPostService
import addPost.domain.model.AddPost
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import core.database.USER_TOKEN
import core.network.HttpRoutes
import core.resources.ResourcesService
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_error_posting
import infotraffic.composeapp.generated.resources.user_not_logged_in
import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult

class AddPostServiceImpl(
    private val client: HttpClient,
    private val dataStore: DataStore<Preferences>,
    private val resourcesService: ResourcesService,
) : AddPostService {
    @OptIn(ExperimentalResourceApi::class)
    override suspend fun addPost(post: AddPost): ApiResult<Unit> =
        ApiResult {
            val token = dataStore.data.map { preferences ->
                preferences[USER_TOKEN]
            }.first()

            token?.let {
                val response = client.post {
                    url(HttpRoutes.ADD_POST)
                    contentType(ContentType.MultiPart.FormData)
                    bearerAuth(it)
                    setBody(
                        MultiPartFormDataContent(
                            formData {
                                append("name", post.title)
                                if (post.body.isNotEmpty() && post.body.isNotBlank()) {
                                    append("description", post.body)
                                }
                                resourcesService.fetchResource(post.pictureUri)?.let { resource ->
                                    append("media", resource, Headers.build {
                                        append(HttpHeaders.ContentType, "image/jpeg")
                                        append(HttpHeaders.ContentDisposition, "filename=image.png")
                                    })
                                }
                            }
                        ))
                }
                when (response.status.value) {
                    200, 201 -> Unit
                    else -> throw Exception(getString(Res.string.add_post_error_posting))
                }
            } ?: throw Exception(getString(Res.string.user_not_logged_in))

        }
}
