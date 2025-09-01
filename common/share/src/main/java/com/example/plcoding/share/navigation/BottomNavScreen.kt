package com.example.plcoding.share.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavScreen(
    val route: String,
    val label: String? = null,
    val icon: ImageVector? = null
) {
    object Home: BottomNavScreen(
        route = NavRoute.HOME_ROUTE,
        label = "Home",
        icon = Icons.Default.Home
    )

    object Search: BottomNavScreen(
        route = NavRoute.SEARCH_ROUTE,
        label = "Explore",
        icon = Icons.Default.Search
    )

    object Save: BottomNavScreen(
        route = NavRoute.SAVE_ROUTE,
        label = "Favorite",
        icon = Icons.Default.FavoriteBorder
    )
}