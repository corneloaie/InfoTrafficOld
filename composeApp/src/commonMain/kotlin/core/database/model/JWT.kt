package core.database.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A representation of the JWT (JSON Web Token) model.
 *
 * This data class represents the JWT object with its various fields:
 * "role", "userId", "email", "expiration" time, "nbf (Not Before Time)", "exp (Expiration Time)" and "iat (Issued At Time)".
 * Each field is annotated with @Serializable which indicates that an instance of this class
 * can be transformed to JSON and vice versa, using Kotlin's serialization.
 *
 * Note: Some field names have a custom serial name annotation (@SerialName) that is used for JSON serialization/deserialization.
 */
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
