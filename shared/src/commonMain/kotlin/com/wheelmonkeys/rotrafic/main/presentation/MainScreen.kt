package com.wheelmonkeys.rotrafic.main.presentation

//object MainScreen : Screen {
//    @Composable
//    override fun Content() {
//            Scaffold(
//                bottomBar = {
//                    NavigationBar{
//                        TabNavigationItem(FeedTab)
//                        TabNavigationItem(ChatTab)
//                        TabNavigationItem(NotificationsTab)
//                        TabNavigationItem(ProfileTab)
//                    }
//                },
//                floatingActionButton = {
//                    FloatingActionButton(
//                        onClick = {
//
//                        }
//                    ) {
//                        Icon(
//                            imageVector = Icons.Rounded.Add,
//                            contentDescription = "Add Post"
//                        )
//                    }
//                }
//            ) {
//            FeedTab
//        }
//    }
//}
//
//@Composable
//private fun RowScope.TabNavigationItem(tab: Tab) {
//    val tabNavigator = LocalTabNavigator.current
//
//    NavigationBarItem(
//        selected = tabNavigator.current == tab,
//        onClick = { tabNavigator.current = tab },
//        icon = {
//            tab.options.icon?.let {
//                Icon(painter = it, contentDescription = tab.options.title)
//            }
//        },
//        label = { Text(tab.options.title) }
//    )
//}