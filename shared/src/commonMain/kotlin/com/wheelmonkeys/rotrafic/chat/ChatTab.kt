package com.wheelmonkeys.rotrafic.chat

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

object ChatTab : Tab {
    @Composable
    override fun Content() {
        Text("Chat")
    }

    override val options: TabOptions
        @Composable
        get()  {
            val title = "Chat"
            val icon = rememberVectorPainter(Icons.Rounded.Chat)

            return remember {
                TabOptions(
                    index = 0u,
                    title = title,
                    icon = icon
                )
            }
        }
}