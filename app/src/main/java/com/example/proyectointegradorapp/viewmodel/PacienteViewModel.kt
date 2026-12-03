package com.example.proyectointegradorapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectointegradorapp.data.local.AppDatabase
import com.example.proyectointegradorapp.data.local.PacienteEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacienteViewModel(application: Application) : AndroidViewModel(application) {

    private val pacienteDao = AppDatabase.getDatabase(application).pacienteDao()

    val pacientes: StateFlow<List<PacienteEntity>> = pacienteDao.obtenerPacientes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarPaciente(nombre: String, documento: String, edad: Int, diagnostico: String) {
        viewModelScope.launch {
            val nuevoPaciente = PacienteEntity(
                nombre = nombre.trim(),
                documento = documento.trim(),
                edad = edad,
                diagnostico = diagnostico.trim()
            )
            pacienteDao.insertarPaciente(nuevoPaciente)
        }
    }

    fun eliminarPaciente(paciente: PacienteEntity) {
        viewModelScope.launch {
            pacienteDao.eliminarPaciente(paciente)
        }
    }
}