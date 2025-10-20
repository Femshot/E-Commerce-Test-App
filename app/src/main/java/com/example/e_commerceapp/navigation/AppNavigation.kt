package com.example.e_commerceapp.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.e_commerceapp.ui.screens.ProductDetailScreen
import com.example.e_commerceapp.ui.screens.ProductListScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController, startDestination = "list") {
        composable(route = "list") { ProductListScreen(navController) }
        composable( "details/{productId}" ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toInt()

//            if (productId != null) {
//                ProductDetailScreen(productId, navController)
//            }
            ProductDetailScreen(productId ?: 0)
        }
    }
}