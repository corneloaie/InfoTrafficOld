package com.wheelmonkeys.rotrafic.feed.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.app.presentation.AppScreenModel
import com.wheelmonkeys.rotrafic.app.presentation.model.SnackbarUiModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.feed.presentation.FeedEffect
import com.wheelmonkeys.rotrafic.feed.presentation.FeedIntent
import com.wheelmonkeys.rotrafic.feed.presentation.FeedScreenModel

object FeedTab : Tab {
    @Composable
    override fun Content() {
        val feedScreenModel = getScreenModel<FeedScreenModel>()

        val navigator = LocalNavigator.currentOrThrow.parent
        val appScreenModel = navigator?.getNavigatorScreenModel<AppScreenModel>()

        LaunchedEffect(feedScreenModel) {
            feedScreenModel.effect.collect {
                when (it) {
                    is FeedEffect.Error -> {
                        appScreenModel?.acceptIntent(
                            AppIntent.ShowSnackbar(
                                SnackbarUiModel(
                                    message = it.message,
                                )
                            )
                        )
                    }
                }
            }
        }

        LaunchedEffect(navigator) {
            feedScreenModel.acceptIntent(FeedIntent.GetFeed)
        }
        _FeedScreen(feedScreenModel = feedScreenModel)
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "Feed"
            val icon = rememberVectorPainter(Icons.Rounded.Home)

            return remember {
                TabOptions(
                    index = 0u,
                    title = title,
                    icon = icon
                )
            }
        }
}

@Composable
private fun _FeedScreen(feedScreenModel: FeedScreenModel) {
    val state by feedScreenModel.state.collectAsState()

    LazyColumn {
        items(state.feed) { post ->

//            FeedItem(feedItem = feedItem)
        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = RoTraficTheme.dimensions.size06)
                    .width(RoTraficTheme.dimensions.size08)
            )
        }
    }
}