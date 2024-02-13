package com.wheelmonkeys.rotrafic.login.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    @SerialName(value = "activationCode")
    val activationCode: Int? = null,
    @SerialName(value = "email")
    val email: String? = null,
    @SerialName(value = "enabled")
    val enabled: Boolean? = null,
    @SerialName(value = "firstName")
    val firstName: String? = null,
    @SerialName(value = "id")
    val id: String? = null,
    @SerialName(value = "lastName")
    val lastName: String? = null,
    @SerialName(value = "token")
    val token: String? = null,
    @SerialName(value = "username")
    val username: String? = null
)
