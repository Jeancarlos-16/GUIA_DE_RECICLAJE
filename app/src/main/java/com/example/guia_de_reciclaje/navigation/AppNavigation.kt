package com.example.guia_de_reciclaje.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.guia_de_reciclaje.screens.LoginScreen
import com.example.guia_de_reciclaje.screens.MenuPrincipalScreen
import com.example.guia_de_reciclaje.screens.RegisterScreen
import com.example.guia_de_reciclaje.screens.MaterialesScreen
import com.example.guia_de_reciclaje.screens.ConsejosScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // Pantalla de Login
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("menu_principal") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        // Pantalla de Registro
        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                }
            )
        }

        // Menú Principal con Botones
        composable("menu_principal") {
            MenuPrincipalScreen(navController = navController)
        }

        // Pantalla de Materiales - ✅ PASAR navController
        composable("materiales") {
            MaterialesScreen(navController = navController)
        }

        // Pantalla de Consejos - ✅ PASAR navController
        composable("consejos") {
            ConsejosScreen(navController = navController)
        }
    }
}

