package com.example.vkcourseapp.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkcourseapp.presentation.appdetails.AppDetailsScreen
import com.example.vkcourseapp.presentation.appslist.AppsListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "apps"
    ) {
        composable("apps") {
            AppsListScreen(
                onAppClick = { app ->
                    navController.navigate("details/${app.id}")
                }
            )
        }

        composable(
            route = "details/{appId}",
            arguments = listOf(
                navArgument("appId") {
                    type = NavType.StringType
                }
            )
        ) {
            AppDetailsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onShowcaseAppClick = {
                    navController.navigate("apps") {
                        popUpTo("apps") { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}