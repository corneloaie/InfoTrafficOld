package feed.presentation

import feed.domain.model.Post

sealed interface FeedEffect {
    data class Error(val message: String) : FeedEffect
    data class NavigateToDetail(val post: Post) : FeedEffect
}
