package com.wheelmonkeys.rotrafic.feed.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

object FeedTab : Tab {
    @Composable
    override fun Content() {
        _FeedScreen()
    }

    override val options: TabOptions
        @Composable
        get()  {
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
private fun _FeedScreen() {
    Text("Feed")
}