package com.wheelmonkeys.rotrafic.auth.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserCredentials(
    @SerialName(value = "username") var email: String?,
    @SerialName(value = "password") var password: String?
)
