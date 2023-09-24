package com.wheelmonkeys.rotrafic.core.network.data

import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.auth.domain.model.UserToken
import com.wheelmonkeys.rotrafic.core.network.HttpRoutes
import com.wheelmonkeys.rotrafic.core.network.domain.RoTraficService
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType

class RoTraficServiceImpl(private val client: HttpClient) : RoTraficService {
    override suspend fun loginUser(userCredentials: UserCredentials): UserToken? {
        return try {
            val response = client.post {
                url(HttpRoutes.LOGIN)
                contentType(ContentType.Application.Json)
                setBody(userCredentials)
            }
            response.body<UserToken>()
        } catch (e: RedirectResponseException) {
            null
        }
    }
}