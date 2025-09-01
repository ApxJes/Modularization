package com.example.plcoding.details.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.plcoding.details.presentation.components.DetailsScreen
import com.example.plcoding.share.model.Article
import com.example.plcoding.share.navigation.NavRoute
import kotlinx.serialization.json.Json

fun NavGraphBuilder.detailsNavGraph(
    navController: NavController,
){
    composable(
        route = "${NavRoute.DETAILS_ROUTE}/{article}",
        arguments = listOf(navArgument("article") { type = NavType.StringType })
    ) { backStackEntry ->
        val json = backStackEntry.arguments?.getString("article")
        val article = json?.let { Json.decodeFromString<Article>(it) }
        article?.let { DetailsScreen(
            article = it,
            navController = navController,
            onSaveClick = {

            }
        ) }
    }

}