package postDetails.presentation

import feed.domain.model.Comment
import kotlinx.serialization.Serializable

@Serializable
data class PostDetailsState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val comments: List<Comment> = emptyList()
) {

    sealed interface PartialState {
        data class PostDetailsLoaded(val posts: List<Comment>) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class LikeComment(val post: Comment) : PartialState
    }
}
