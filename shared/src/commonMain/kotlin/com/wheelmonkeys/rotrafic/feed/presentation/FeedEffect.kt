package com.wheelmonkeys.rotrafic.feed.presentation

sealed interface FeedEffect {
    data class Error(val message: String) : FeedEffect
}