package com.wheelmonkeys.rotrafic.login.data

import com.wheelmonkeys.rotrafic.login.domain.AuthService
import com.wheelmonkeys.rotrafic.login.domain.model.AuthResponse
import com.wheelmonkeys.rotrafic.login.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.core.network.HttpRoutes
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import pro.respawn.apiresult.ApiResult

class AuthServiceImpl(private val client: HttpClient) : AuthService {
    override suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse> =
        ApiResult {
            val response = client.post {
                url(HttpRoutes.LOGIN)
                contentType(ContentType.Application.Json)
                setBody(userCredentials)
            }
            when(response.status.value) {
                200 -> response.body<AuthResponse>()
                else -> throw Exception(LoginStrings.LOGIN_ERROR.localize())
            }

            response.body<AuthResponse>()
        }
}
