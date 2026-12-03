package com.example.proyectointegradorapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectointegradorapp.data.remote.RetrofitClient
import com.example.proyectointegradorapp.model.ReportePost
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface RedUiState {
    data object Cargando : RedUiState
    data class Exito(
        val reportes: List<ReportePost>,
        val mensajeConfirmacion: String? = null
    ) : RedUiState
    data class Error(val mensaje: String) : RedUiState
}

class RedViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<RedUiState>(RedUiState.Cargando)
    val uiState: StateFlow<RedUiState> = _uiState.asStateFlow()

    private val _enviando = MutableStateFlow(false)
    val enviando: StateFlow<Boolean> = _enviando.asStateFlow()

    init {
        cargarReportes()
    }

    fun cargarReportes() {
        viewModelScope.launch {
            _uiState.value = RedUiState.Cargando
            try {
                val listaRemota = RetrofitClient.apiService.obtenerReportes().take(10)
                val reportesEnEspanol = listaRemota.map { post ->
                    val id = post.id ?: 1
                    ReportePost(
                        id = id,
                        userId = post.userId,
                        title = "Reporte Clínico #$id - Seguimiento General",
                        body = "Registro sincronizado desde servidor remoto. Estado del paciente estable y parámetros dentro de rangos normales."
                    )
                }
                _uiState.value = RedUiState.Exito(reportes = reportesEnEspanol)
            } catch (e: Exception) {
                _uiState.value = RedUiState.Error(
                    mensaje = "Error de conexión: ${e.localizedMessage ?: "Verifica tu acceso a Internet"}"
                )
            }
        }
    }

    fun enviarReporte(titulo: String, cuerpo: String) {
        viewModelScope.launch {
            val estadoActual = _uiState.value
            val listaPrevia = if (estadoActual is RedUiState.Exito) estadoActual.reportes else emptyList()

            _enviando.value = true
            try {
                val nuevoPost = ReportePost(
                    userId = 1,
                    title = titulo.trim(),
                    body = cuerpo.trim()
                )
                val respuestaServidor = RetrofitClient.apiService.publicarReporte(nuevoPost)

                // Se inserta al inicio de la lista visible para reflejar la respuesta HTTP 201
                val listaActualizada = listOf(respuestaServidor) + listaPrevia
                _uiState.value = RedUiState.Exito(
                    reportes = listaActualizada,
                    mensajeConfirmacion = "Reporte enviado con éxito (ID asignado: ${respuestaServidor.id})"
                )
            } catch (e: Exception) {
                _uiState.value = RedUiState.Error(
                    mensaje = "No se pudo publicar el reporte: ${e.localizedMessage ?: "Sin conexión"}"
                )
            } finally {
                _enviando.value = false
            }
        }
    }
}