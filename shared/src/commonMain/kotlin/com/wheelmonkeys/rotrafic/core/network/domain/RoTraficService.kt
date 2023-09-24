package com.wheelmonkeys.rotrafic.core.network.domain

import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.auth.domain.model.UserToken
import com.wheelmonkeys.rotrafic.core.network.data.RoTraficServiceImpl
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

interface RoTraficService {

    suspend fun loginUser(userCredentials: UserCredentials): UserToken?

    companion object {
        fun create(): RoTraficService {
            return RoTraficServiceImpl(
                client = HttpClient {
                    install(ContentNegotiation) {
                        json(
                            json = Json {
                                prettyPrint = true
                                ignoreUnknownKeys = true
                                isLenient = true
                            }
                        )
                    }

                    install(Logging) {
                        logger = Logger.DEFAULT
                        level = LogLevel.ALL
                    }
                }
            )
        }
    }
}