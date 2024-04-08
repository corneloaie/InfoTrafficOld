package addPost.presentation

sealed interface AddPostIntent {
    data class SendPost(val title: String, val body: String? = null, val image: ByteArray? = null) :
        AddPostIntent {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false

            other as SendPost

            if (title != other.title) return false
            if (body != other.body) return false
            if (image != null) {
                if (other.image == null) return false
                if (!image.contentEquals(other.image)) return false
            } else if (other.image != null) return false

            return true
        }

        override fun hashCode(): Int {
            var result = title.hashCode()
            result = 31 * result + (body?.hashCode() ?: 0)
            result = 31 * result + (image?.contentHashCode() ?: 0)
            return result
        }
    }

    data class TitleChanged(val title: String) : AddPostIntent
    data class BodyChanged(val body: String) : AddPostIntent
    data object AccessCamera : AddPostIntent
    data object AccessGallery : AddPostIntent
}
