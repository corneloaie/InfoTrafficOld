package com.wheelmonkeys.rotrafic.feed.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
