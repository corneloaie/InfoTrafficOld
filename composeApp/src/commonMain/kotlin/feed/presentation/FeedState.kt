package feed.presentation

import feed.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class FeedState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val feed: List<Post> = emptyList(),
    val isLoadingMore: Boolean = false,
    val likes: List<String>? = null,
) {
    sealed interface PartialState {
        data class LikesLoaded(val likes: List<String>) : PartialState
        data object LoadMore : PartialState
        data class FeedLoaded(val posts: List<Post>) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class PostLiked(val post: Post) : PartialState
    }
}
