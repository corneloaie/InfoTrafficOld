package com.wheelmonkeys.rotrafic.feed

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen

object FeedScreen : Screen {
    @Composable
    override fun Content() {
        Text("Feed")
    }
}