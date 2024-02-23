package com.wheelmonkeys.rotrafic.feed.presentation

sealed interface FeedIntent {
    data object GetFeed : FeedIntent
}