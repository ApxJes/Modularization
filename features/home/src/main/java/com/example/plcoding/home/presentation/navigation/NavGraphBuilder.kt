package com.example.plcoding.home.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.plcoding.home.presentation.components.BreakingNews

fun NavGraphBuilder.homeNavGraph() {
    composable(
        route = HomeNav.ROUTE
    ) {
        BreakingNews()
    }
}