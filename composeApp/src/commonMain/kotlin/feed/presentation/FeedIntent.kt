package feed.presentation

sealed interface FeedIntent {
    data object GetFeed : FeedIntent
}