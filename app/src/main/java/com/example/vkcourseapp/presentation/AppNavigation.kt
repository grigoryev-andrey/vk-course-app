package com.example.vkcourseapp.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkcourseapp.AppsApi
import com.example.vkcourseapp.presentation.appdetails.AppDetailsScreen
import com.example.vkcourseapp.presentation.appdetails.Category
import com.example.vkcourseapp.presentation.appdetails.getApp
import com.example.vkcourseapp.presentation.appslist.AppsListScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val apps = remember {
        AppsApi.getSimilarApps()
    }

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
        ) { backStackEntry ->

            val appId = backStackEntry.arguments?.getString("appId")

            val selectedApp = apps.find {
                it.id == appId
            }

            val baseDetails = remember {
                getApp()
            }

            if (selectedApp != null) {

                val details = baseDetails.copy(
                    name = selectedApp.name,
                    iconUrl = selectedApp.iconUrl,
                    description = selectedApp.description,
                    category = Category.APP
                )

                AppDetailsScreen(
                    appDetails = details,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onShowcaseAppClick = {
                        navController.navigate("apps") {
                            popUpTo("apps") {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}