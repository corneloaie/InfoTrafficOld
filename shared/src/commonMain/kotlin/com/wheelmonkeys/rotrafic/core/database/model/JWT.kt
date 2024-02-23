package com.wheelmonkeys.rotrafic.core.database.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JWT(
    val role: String,
    @SerialName("userId") val userId: String,
    val email: String,
    @SerialName("http://schemas.microsoft.com/ws/2008/06/identity/claims/expiration") val expiration: String,
    val nbf: Long,
    val exp: Long,
    val iat: Long
)
