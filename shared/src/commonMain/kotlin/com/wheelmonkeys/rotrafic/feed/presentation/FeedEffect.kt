package com.wheelmonkeys.rotrafic.feed.presentation

interface FeedEffect {
    data class Error(val message: String) : FeedEffect
}