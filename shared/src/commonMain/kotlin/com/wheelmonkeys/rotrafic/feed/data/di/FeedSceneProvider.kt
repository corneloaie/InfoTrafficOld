package com.wheelmonkeys.rotrafic.feed.data.di

import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.feed.presentation.FeedViewModel
import com.wheelmonkeys.rotrafic.feed.presentation.ui.FeedScreen
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder

fun RouteBuilder.provideFeedScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.Feed.value) {
        onAcceptIntent(
            AppIntent.ShowBottomNavigationAndFloatingAb(
                true
            )
        )
        val feedViewModel = koinViewModel(vmClass = FeedViewModel::class)
        FeedScreen(feedViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}