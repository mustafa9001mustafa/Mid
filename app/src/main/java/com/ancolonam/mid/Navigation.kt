package com.ancolonam.mid

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {

        composable(route = "splash") {
            SplashScreen(navController)
        }
        composable(route = "welcome") {
            WelcomeScreen(navController)
        }
        composable(route = "cart") {
            CartScreen(navController)
        }
        composable(route = "contact") {
            ContactScreen(navController)
        }
    }
}