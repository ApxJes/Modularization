package com.example.plcoding.home.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.plcoding.home.presentation.components.BreakingNews
import com.example.plcoding.share.navigation.NavRoute

fun NavGraphBuilder.homeNavGraph(navController: NavController) {
    composable(
        route = NavRoute.HOME_ROUTE
    ) {
        BreakingNews(navController = navController)
    }
}