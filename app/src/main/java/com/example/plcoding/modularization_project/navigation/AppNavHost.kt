package com.example.plcoding.modularization_project.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.plcoding.details.presentation.navigation.detailsNavGraph
import com.example.plcoding.home.presentation.components.BreakingNews
import com.example.plcoding.home.presentation.navigation.homeNavGraph
import com.example.plcoding.share.navigation.BottomNavScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()
    val bottomNavItem = listOf(
        BottomNavScreen.Home,
        BottomNavScreen.Search,
        BottomNavScreen.Save,
    )

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                items = bottomNavItem
            )
        }
    ) {
        Box(modifier = Modifier.padding(it)) {
            NavHost(
                navController = navController,
                startDestination = BottomNavScreen.Home.route
            ) {
                homeNavGraph(navController = navController)
                detailsNavGraph(navController = navController)
            }
        }
    }

}