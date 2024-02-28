package com.wheelmonkeys.rotrafic.app.presentation.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.wheelmonkeys.rotrafic.app.domain.bottomNavItems
import moe.tlaster.precompose.navigation.NavOptions
import moe.tlaster.precompose.navigation.Navigator

@Composable
fun AppBottomBar(
    currentRoute: String,
    navigator: Navigator
) {
    NavigationBar {
        bottomNavItems.forEach { navItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = rememberVectorPainter(navItem.third),
                        contentDescription = navItem.second
                    )
                },
                label = { Text(navItem.second) },
                selected = currentRoute == navItem.first,
                onClick = {
                    navigator.navigate(
                        route = navItem.first, options = NavOptions(
                            launchSingleTop = true,
                        )
                    )
                }
            )
        }
    }
}