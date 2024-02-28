package com.wheelmonkeys.rotrafic.login.data

import com.wheelmonkeys.rotrafic.core.network.HttpRoutes
import com.wheelmonkeys.rotrafic.login.domain.LoginService
import com.wheelmonkeys.rotrafic.login.domain.model.AuthResponse
import com.wheelmonkeys.rotrafic.login.domain.model.UserCredentials
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import pro.respawn.apiresult.ApiResult

class LoginServiceImpl(private val client: HttpClient) : LoginService {
    override suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse> =
        ApiResult {
            val response = client.post {
                url(HttpRoutes.LOGIN)
                contentType(ContentType.Application.Json)
                setBody(userCredentials)
            }
            when (response.status.value) {
                200 -> response.body<AuthResponse>()
                else -> throw Exception(LoginStrings.LOGIN_ERROR.localize())
            }
        }
}
