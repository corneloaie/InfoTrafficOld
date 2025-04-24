package postDetails.presentation

import core.pagination.NO_OFFSET_TRIGGER
import feed.domain.model.Comment
import feed.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class PostDetailsState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val post: Post? = null,
    val comments: List<Comment> = listOf(),
    val paginationOffsetTrigger: Int = NO_OFFSET_TRIGGER,
) {

    sealed interface PartialState {
        data class PostDetailsLoaded(val post: Post) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class LikedPost(val post: Post) : PartialState
        data class CommentsLoaded(val comments: List<Comment>) : PartialState
    }
}
