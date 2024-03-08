package login.data

import core.network.HttpRoutes
import login.domain.LoginService
import login.domain.model.AuthResponse
import login.domain.model.UserCredentials
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.login_error

class LoginServiceImpl(private val client: HttpClient) : LoginService {
    @OptIn(ExperimentalResourceApi::class)
    override suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse> =
        ApiResult {
            val response = client.post {
                url(HttpRoutes.LOGIN)
                contentType(ContentType.Application.Json)
                setBody(userCredentials)
            }
            when (response.status.value) {
                200 -> response.body<AuthResponse>()
                else -> throw Exception(getString(Res.string.login_error))
            }
        }
}
