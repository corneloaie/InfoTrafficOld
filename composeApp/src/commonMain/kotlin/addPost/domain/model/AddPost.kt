package addPost.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddPost(
    @SerialName(value = "name")
    val title: String,
    @SerialName(value = "description")
    val description: String?
)
