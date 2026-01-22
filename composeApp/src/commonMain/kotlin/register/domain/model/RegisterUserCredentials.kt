package register.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterUserCredentials(
    @SerialName(value = "email") val email: String?,
    @SerialName(value = "password") val password: String?
)
