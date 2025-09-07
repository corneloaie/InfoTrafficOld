package addPost.domain.model

data class AddPost(
    val title: String,
    val body: String,
    val pictureUri: String?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as AddPost

        if (title != other.title) return false
        if (body != other.body) return false
        if (pictureUri != null) return false

        return true
    }

    override fun hashCode(): Int {
        var result = title.hashCode()
        result = 31 * result + body.hashCode()
        result = 31 * result + pictureUri.hashCode()
        return result
    }
}
