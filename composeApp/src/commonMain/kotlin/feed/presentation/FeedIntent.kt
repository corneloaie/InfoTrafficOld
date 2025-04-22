package feed.presentation

import feed.domain.model.Post

sealed interface FeedIntent {
    data object GetFeed : FeedIntent
    data class LikePost(val post: Post) : FeedIntent
    data class SharePost(val post: Post) : FeedIntent
    data class CommentPost(val post: Post) : FeedIntent
}
