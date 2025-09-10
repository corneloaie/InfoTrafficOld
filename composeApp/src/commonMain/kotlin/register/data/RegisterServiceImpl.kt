package register.data

import core.network.HttpRoutes
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.register_error
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.ApiResult
import register.data.model.RegisterAuthResponse
import register.domain.RegisterService
import register.domain.model.RegisterUserCredentials
import register.domain.model.RegisterValidationCredentials

class RegisterServiceImpl(private val client: HttpClient) : RegisterService {
    override suspend fun register(
        email: String,
        password: String
    ): ApiResult<RegisterAuthResponse> = ApiResult {
        val response = client.post {
            url(HttpRoutes.REGISTER)
            contentType(ContentType.Application.Json)
            setBody(RegisterUserCredentials(email, password))
        }
        when (response.status.value) {
            200 -> response.body<RegisterAuthResponse>()
            else -> throw Exception(getString(Res.string.register_error))
        }
    }

    override suspend fun validateRegistration(
        email: String,
        code: String
    ): ApiResult<Unit> = ApiResult {
        val response  = client.post {
            url(HttpRoutes.VALIDATE_REGISTRATION)
            contentType(ContentType.Application.Json)
            setBody(RegisterValidationCredentials(email, code))
        }
        when (response.status.value) {
            200 -> response.body<Unit>()
            else -> throw Exception(getString(Res.string.register_error))
        }
    }
}