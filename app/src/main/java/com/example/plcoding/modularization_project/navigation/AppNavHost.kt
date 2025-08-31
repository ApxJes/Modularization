package com.example.plcoding.modularization_project.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.plcoding.home.presentation.navigation.HomeNav
import com.example.plcoding.home.presentation.navigation.homeNavGraph

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = HomeNav.ROUTE
    ) {
        homeNavGraph()
    }
}