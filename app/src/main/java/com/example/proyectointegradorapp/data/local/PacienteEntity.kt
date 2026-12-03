package com.example.proyectointegradorapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pacientes")
data class PacienteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val documento: String,
    val edad: Int,
    val diagnostico: String
)