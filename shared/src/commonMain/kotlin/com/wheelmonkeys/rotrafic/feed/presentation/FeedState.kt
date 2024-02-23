package com.wheelmonkeys.rotrafic.feed.presentation

import com.wheelmonkeys.rotrafic.feed.domain.model.Post

data class FeedState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val posts: List<Post> = emptyList()
) {
    sealed interface PartialState {
        data class FeedLoaded(val posts: List<Post>) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
    }
}
