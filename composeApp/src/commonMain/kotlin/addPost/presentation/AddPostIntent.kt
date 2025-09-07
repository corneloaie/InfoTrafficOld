package addPost.presentation

sealed interface AddPostIntent {
    data class SendPost(val title: String, val body: String, val pictureUri: String?) :
        AddPostIntent {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false

            other as SendPost

            if (title != other.title) return false
            if (body != other.body) return false
            if (pictureUri != other.pictureUri) return false

            return true
        }

        override fun hashCode(): Int {
            var result = title.hashCode()
            result = 31 * result + body.hashCode()
            result = 31 * result + pictureUri.hashCode()
            return result
        }

    }

    data class TitleChanged(val title: String) : AddPostIntent
    data class BodyChanged(val body: String) : AddPostIntent
    data object AccessCamera : AddPostIntent
    data object AccessGallery : AddPostIntent
}
