package com.example.proyectointegradorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.proyectointegradorapp.navigation.MainScreen
import com.example.proyectointegradorapp.ui.theme.ProyectoIntegradorAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoIntegradorAppTheme {
                MainScreen()
            }
        }
    }
}