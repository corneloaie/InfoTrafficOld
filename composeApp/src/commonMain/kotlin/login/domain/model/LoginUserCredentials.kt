package login.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginUserCredentials(
    @SerialName(value = "username") val email: String?,
    @SerialName(value = "password") val password: String?
)
