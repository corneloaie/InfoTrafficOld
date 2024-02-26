package com.wheelmonkeys.rotrafic.feed.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.feed.presentation.FeedViewModel

//object FeedTab : Tab {
//    @Composable
//    override fun Content() {
//        val feedScreenModel = koinViewModel(vmClass = FeedViewModel::class)
//
//
//        val appScreenModel = koinViewModel(vmClass = AppViewModel::class)
//
//        LaunchedEffect(feedScreenModel) {
//            feedScreenModel.effect.collect {
//                when (it) {
//                    is FeedEffect.Error -> {
//                        appScreenModel.acceptIntent(
//                            AppIntent.ShowSnackbar(
//                                SnackbarUiModel(
//                                    message = it.message,
//                                )
//                            )
//                        )
//                    }
//                }
//            }
//        }
//
//        _FeedScreen(feedScreenModel = feedScreenModel)
//    }
//
//    override val options: TabOptions
//        @Composable
//        get() {
//            val title = "Feed"
//            val icon = rememberVectorPainter(Icons.Rounded.Home)
//
//            return remember {
//                TabOptions(
//                    index = 0u,
//                    title = title,
//                    icon = icon
//                )
//            }
//        }
//}

@Composable
fun FeedScreen(feedScreenModel: FeedViewModel) {
    val state by feedScreenModel.uiState.collectAsState()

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