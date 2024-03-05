package feed.domain.model

import feed.domain.model.Comment
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
data class Post(
    @SerialName(value = "authorId")
    val authorId: String? = null,
    @SerialName(value = "comments")
    val comments: List<Comment>? = null,
    @SerialName(value = "createdAt")
    val createdAt: Long? = null,
    @SerialName(value = "description")
    val description: String? = null,
    @SerialName(value = "id")
    val id: String? = null,
    @SerialName(value = "lastUpdated")
    val lastUpdated: String? = null,
    @SerialName(value = "likes")
    val likes: Int? = null,
    @SerialName(value = "name")
    val name: String? = null,
    @SerialName(value = "pictureLinks")
    val pictureLinks: List<String>? = null,
    @SerialName(value = "reports")
    val reports: Int? = null,
    @SerialName(value = "verifications")
    val verifications: Int? = null,
    @SerialName(value = "verified")
    val verified: Boolean? = null,
    @Transient
    var isLiked: Boolean? = null,
    @Transient
    var createAtDisplay: String? = null
)
