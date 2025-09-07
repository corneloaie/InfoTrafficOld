package addPost.presentation

import kotlinx.serialization.Serializable

@Serializable
data class AddPostState(
    val title: String = "",
    val body: String = "",
    val pictureUri: String? = null,
    val isLoading: Boolean = false,
    val isPostButtonEnabled: Boolean = false,
) {
    sealed interface PartialState {
        data object SendingPost : PartialState
        data object SuccessSendingPost : PartialState
        data object ErrorSendingPost : PartialState
        data class TitleChanged(val title: String) : PartialState
        data class BodyChanged(val body: String) : PartialState
        data class ResourceAdded(val pictureUri: String?) : PartialState
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as AddPostState

        if (title != other.title) return false
        if (body != other.body) return false
        if (pictureUri != other.pictureUri) return false
        if (isLoading != other.isLoading) return false
        if (isPostButtonEnabled != other.isPostButtonEnabled) return false

        return true
    }

    override fun hashCode(): Int {
        var result = title.hashCode()
        result = 31 * result + body.hashCode()
        result = 31 * result + pictureUri.hashCode()
        result = 31 * result + isLoading.hashCode()
        result = 31 * result + isPostButtonEnabled.hashCode()
        return result
    }
}
