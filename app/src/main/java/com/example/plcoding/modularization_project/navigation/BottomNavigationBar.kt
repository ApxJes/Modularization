package com.example.plcoding.modularization_project.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.plcoding.share.navigation.BottomNavScreen

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    items: List<BottomNavScreen>
) {

    NavigationBar {
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route

        items.forEach { bottomNavScreen ->
            NavigationBarItem(
                icon = {
                    bottomNavScreen.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = bottomNavScreen.label
                        )
                    }
                },
                label = {
                    bottomNavScreen.label?.let {
                        Text(text = it)
                    }
                },
                selected = currentRoute == bottomNavScreen.route,
                onClick = {
                    if (currentRoute != bottomNavScreen.route) {
                        navController.navigate(bottomNavScreen.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }
}