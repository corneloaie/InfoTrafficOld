package feed.data.di

import app.domain.AppRoutes
import app.presentation.AppIntent
import feed.presentation.FeedViewModel
import feed.presentation.ui.FeedScreen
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