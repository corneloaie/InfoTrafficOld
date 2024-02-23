package com.wheelmonkeys.rotrafic.feed.presentation.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.wheelmonkeys.rotrafic.feed.presentation.FeedIntent
import com.wheelmonkeys.rotrafic.feed.presentation.FeedScreenModel

object FeedTab : Tab {
    @Composable
    override fun Content() {
        val feedScreenModel = getScreenModel<FeedScreenModel>()

        LaunchedEffect(feedScreenModel) {
            feedScreenModel.init()
        }

        LaunchedEffect(feedScreenModel) {
            feedScreenModel.effect.collect {
                when (it) {
                    // TODO Handle effects
                }
            }
        }

        LaunchedEffect(feedScreenModel) {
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
    LazyColumn {

    }
}