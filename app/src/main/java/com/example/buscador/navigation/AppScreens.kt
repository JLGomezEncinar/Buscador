package com.example.buscador.navigation

sealed class AppScreens (val route: String) {
    object MainScreen: AppScreens (route = "main_screen")

    object  ObjetivosScreen: AppScreens (route = "objetivos_screen")

}