package com.example.proyectointegradorapp.model

data class SensorData(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f,
    val magnitud: Float = 0f,
    val estado: String = "En reposo",
    val sensorDisponible: Boolean = true
)