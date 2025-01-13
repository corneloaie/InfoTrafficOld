package postDetails.presentation

import feed.domain.model.Comment
import feed.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class PostDetailsState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val post: Post? = null,
) {

    sealed interface PartialState {
        data class PostDetailsLoaded(val post: Post) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class LikedPost(val post: Post) : PartialState
    }
}
