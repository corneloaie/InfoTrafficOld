package postDetails.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CommentContent(
    @SerialName(value = "content")
    val contnet: String,
)