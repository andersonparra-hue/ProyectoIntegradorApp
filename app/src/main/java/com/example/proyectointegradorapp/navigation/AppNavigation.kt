package com.example.proyectointegradorapp.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proyectointegradorapp.view.PacientesScreen
import com.example.proyectointegradorapp.view.RedScreen
import com.example.proyectointegradorapp.view.SensorScreen

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Sensores : BottomNavItem("sensores", "Sensores", Icons.Default.Sensors)
    data object Pacientes : BottomNavItem("pacientes", "Pacientes", Icons.Default.MedicalServices)
    data object Red : BottomNavItem("red", "Red", Icons.Default.Cloud)
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val items = listOf(
        BottomNavItem.Sensores,
        BottomNavItem.Pacientes,
        BottomNavItem.Red
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { item ->
                    val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true

                    NavigationBarItem(
                        icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                        label = { Text(text = item.title) },
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                // Evita acumular pantallas en la pila y conserva el estado de cada pestaña
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Sensores.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Sensores.route) {
                SensorScreen()
            }
            composable(BottomNavItem.Pacientes.route) {
                PacientesScreen()
            }
            composable(BottomNavItem.Red.route) {
                RedScreen()
            }
        }
    }
}