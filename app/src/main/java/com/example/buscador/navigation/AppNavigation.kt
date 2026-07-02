package com.example.buscador.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.buscador.screens.MainScreen
import com.example.buscador.screens.ObjetivosScreen


@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AppScreens.MainScreen.route
    ) {
        composable(route = AppScreens.MainScreen.route) { MainScreen(navController = navController) }
        composable (route = AppScreens.ObjetivosScreen.route){ ObjetivosScreen(navController = navController) }
    }

}