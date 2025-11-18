package com.example.guia_de_reciclaje.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen(navController: NavHostController) {

    // Estado para la pestaña seleccionada
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Guía de Reciclaje",
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF2E7D32)
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF2E7D32)
            ) {
                // Pestaña Materiales
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.PlayArrow,
                            contentDescription = "Materiales"
                        )
                    },
                    label = { Text("Materiales") },
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        navController.navigate("materiales") {
                            popUpTo("main_menu") { inclusive = false }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color(0xFFA5D6A7),
                        unselectedTextColor = Color(0xFFA5D6A7),
                        indicatorColor = Color(0xFF1B5E20)
                    )
                )

                // Pestaña Consejos
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = "Consejos"
                        )
                    },
                    label = { Text("Consejos") },
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate("consejos") {
                            popUpTo("main_menu") { inclusive = false }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color(0xFFA5D6A7),
                        unselectedTextColor = Color(0xFFA5D6A7),
                        indicatorColor = Color(0xFF1B5E20)
                    )
                )

                // Pestaña Salir
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = "Salir"
                        )
                    },
                    label = { Text("Salir") },
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate("login") {
                            popUpTo("main_menu") { inclusive = true }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color(0xFFA5D6A7),
                        unselectedTextColor = Color(0xFFA5D6A7),
                        indicatorColor = Color(0xFF1B5E20)
                    )
                )
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Contenido dinámico basado en la pestaña seleccionada
            when (selectedTab) {
                0 -> MaterialesScreen(navController)
                1 -> ConsejosScreen(navController)
                // La pestaña 2 (Salir) maneja la navegación directamente
            }
        }
    }
}
