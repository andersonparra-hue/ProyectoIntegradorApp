package com.example.proyectointegradorapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.proyectointegradorapp.model.SensorData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.sqrt

class SensorViewModel : ViewModel() {

    private val _sensorData = MutableStateFlow(SensorData())
    val sensorData: StateFlow<SensorData> = _sensorData.asStateFlow()

    fun actualizarLectura(x: Float, y: Float, z: Float) {
        val magnitud = sqrt(x * x + y * y + z * z)
        val estado = when {
            magnitud > 15f -> "Movimiento brusco / Agitación"
            magnitud > 11f || magnitud < 8.5f -> "En movimiento"
            else -> "En reposo (Gravedad estándar)"
        }

        _sensorData.value = SensorData(
            x = x,
            y = y,
            z = z,
            magnitud = magnitud,
            estado = estado,
            sensorDisponible = true
        )
    }

    fun setSensorNoDisponible() {
        _sensorData.value = _sensorData.value.copy(
            sensorDisponible = false,
            estado = "Acelerómetro no disponible en este dispositivo"
        )
    }
}