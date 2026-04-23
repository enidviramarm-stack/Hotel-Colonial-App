package com.example.apphotel

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apphotel.screens.HomeScreen
import com.example.apphotel.screens.LoginScreen
import com.example.apphotel.screens.ProfileScreen
import com.example.apphotel.screens.RegisterScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // NavHost es el contenedor que irá cambiando las pantallas.
    // startDestination indica con cuál pantalla arranca la app.
    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(navController = navController)
        }

        composable("home") {
            HomeScreen(navController = navController)
        }

        composable("profile") {
            // Registramos la nueva ruta del perfil
            ProfileScreen(navController = navController)
        }

        // --- AGREGAMOS LA NUEVA PANTALLA AQUÍ ---
        composable("register") {
            RegisterScreen(navController = navController)
        }
    }
}