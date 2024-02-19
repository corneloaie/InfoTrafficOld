package com.wheelmonkeys.rotrafic.notifications

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

object NotificationsTab : Tab {
    @Composable
    override fun Content() {
        Text("Notifications")
    }

    override val options: TabOptions
        @Composable
        get()  {
            val title = "Notifications"
            val icon = rememberVectorPainter(Icons.Rounded.Public)

            return remember {
                TabOptions(
                    index = 0u,
                    title = title,
                    icon = icon
                )
            }
        }
}