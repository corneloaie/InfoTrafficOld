package register.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterValidationCredentials(
    @SerialName(value = "email") val email: String?,
    @SerialName(value = "code") val code: String?
)
