package com.example.swiggy.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.swiggy.ui.viewmodel.SwiggyViewModel
import com.example.swiggy.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    // Ek hi ViewModel instance poore app ke liye
    val swiggyViewModel: SwiggyViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // 1. Home Screen
        composable("home") {
            HomeScreen(navController, swiggyViewModel)
        }

        // 2. Restaurant Menu Screen (ID pass karne ke liye)
        composable(
            route = "restaurant/{restaurantId}",
            arguments = listOf(navArgument("restaurantId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("restaurantId") ?: 0
            RestaurantScreen(id, navController, swiggyViewModel)
        }

        // 3. Cart Screen
        composable("cart") {
            CartScreen(navController, swiggyViewModel)
        }

        // 4. Profile Screen (Dhanush's Profile & Orders)
        composable("profile") {
            ProfileScreen(navController, swiggyViewModel)
        }
    }
}