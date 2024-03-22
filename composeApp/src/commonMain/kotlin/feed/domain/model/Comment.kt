package feed.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * This class represents a Comment in the domain model.
 * It is marked as Serializable, so its instances can be serialized to a string format, and deserialized back.
 *
 * @property authorId The identifier of the author of the comment. This value might be null, and it's serialized as "authorId".
 * @property id The unique identifier for the comment. This value might be null, and it's serialized as "id".
 * @property likes The number of likes the comment has received. This value might be null, and it's serialized as "likes".
 * @property message The actual text of the comment. This value might be null, and it's serialized as "message".
 */
@Serializable
data class Comment(
    @SerialName(value = "authorId")
    val authorId: String?,
    @SerialName(value = "id")
    val id: String?,
    @SerialName(value = "likes")
    val likes: Int?,
    @SerialName(value = "message")
    val message: String?
)
