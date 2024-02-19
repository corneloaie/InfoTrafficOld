package com.wheelmonkeys.rotrafic.main.presentation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import com.wheelmonkeys.rotrafic.chat.ChatTab
import com.wheelmonkeys.rotrafic.feed.presentation.FeedTab
import com.wheelmonkeys.rotrafic.notifications.NotificationsTab
import com.wheelmonkeys.rotrafic.profile.ProfileTab

object MainScreen : Screen {
    @Composable
    override fun Content() {
            TabNavigator(FeedTab) { navigator ->
                Scaffold(
                    bottomBar = {
                        NavigationBar(

                        ) {
                            TabNavigationItem(FeedTab)
                            TabNavigationItem(ChatTab)
                            TabNavigationItem(NotificationsTab)
                            TabNavigationItem(ProfileTab)
                        }
                    },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {

                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = "Add Post"
                            )
                        }
                    }
                ) {
                    CurrentTab()
                }
            }
        }
}

@Composable
private fun RowScope.TabNavigationItem(tab: Tab) {
    val tabNavigator = LocalTabNavigator.current

    NavigationBarItem(
        selected = tabNavigator.current == tab,
        onClick = { tabNavigator.current = tab },
        icon = {
            tab.options.icon?.let {
                Icon(painter = it, contentDescription = tab.options.title)
            }
        },
        label = { Text(tab.options.title) }
    )
}