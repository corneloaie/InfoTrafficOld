package feed.presentation

import feed.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class FeedState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val feed: List<Post> = emptyList(),
) {
    sealed interface PartialState {
        data class FeedLoaded(val posts: List<Post>) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class PostLiked(val post: Post) : PartialState
    }
}
