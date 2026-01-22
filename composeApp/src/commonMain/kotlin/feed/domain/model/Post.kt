package feed.domain.model


import androidx.navigation.NavType
import androidx.savedstate.SavedState
import androidx.savedstate.read
import androidx.savedstate.write
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * A data class representing a Post object.
 *
 * @param authorId The unique identifier of the author. This value is nullable, defaulting to null if not provided.
 * @param comments The list of associated comments. This value is nullable, defaulting to a null if not provided.
 * @param createdAt The timestamp of when the post is created. This value is nullable, defaulting to null if not provided.
 * @param description The description of the post. This value is nullable, defaulting to null if not provided.
 * @param id The unique identifier of the post. This is a required property and cannot be null.
 * @param lastUpdated The last updated timestamp of the post. This value is nullable, defaulting to null if not provided.
 * @param likes The counter of likes. This value is nullable, defaulting to null if not provided.
 * @param name The name of the post. This value is nullable, defaulting to null if not provided.
 * @param pictureLinks A list of URLs to pictures associated with the post. This value is nullable, defaulting to null if not provided.
 * @param reports The number of reports for the post. This value is nullable, defaulting to null if not provided.
 * @param verifications The number of verifications of the post. This value is nullable, defaulting to null if not provided.
 * @param verified Flag indicating whether the post is verified. This value is nullable, defaulting to null if not provided.
 * @param isLiked A transient property to check if the post is liked by the current user or not. This value is mutable and nullable, defaulting to null.
 * @param createAtDisplay A transient property for the display format of the creation date. This value is mutable and nullable, defaulting to null.
 */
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
    val id: String,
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
    var isLiked: Boolean? = null,
    var createAtDisplay: String? = null
)

inline fun <reified T : Any> serializableType(
    isNullableAllowed: Boolean = false,
    json: Json = Json,
) = object : NavType<T>(isNullableAllowed = isNullableAllowed) {
    override fun get(bundle: SavedState, key: String) =
        bundle.read {
            getString(key).let<String, T>(json::decodeFromString)
        }

    override fun parseValue(value: String): T = json.decodeFromString(value)

    override fun serializeAsValue(value: T): String = json.encodeToString(value)

    override fun put(bundle: SavedState, key: String, value: T) {
        bundle.write {
            putString(key, json.encodeToString(value))
        }
    }
}