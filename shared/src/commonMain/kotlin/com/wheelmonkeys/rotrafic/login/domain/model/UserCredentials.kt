package com.wheelmonkeys.rotrafic.login.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserCredentials(
    @SerialName(value = "username") var email: String?,
    @SerialName(value = "password") var password: String?
)
