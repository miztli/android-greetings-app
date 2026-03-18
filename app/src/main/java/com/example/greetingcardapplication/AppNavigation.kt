package com.example.greetingcardapplication

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "homepage") {
        composable("homepage") {
            HomepageScreen(onNavigateToList = { navController.navigate("item_list") })
        }
        composable("item_list") {
            ItemListScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
