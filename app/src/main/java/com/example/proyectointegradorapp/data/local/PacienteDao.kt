package com.example.proyectointegradorapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PacienteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarPaciente(paciente: PacienteEntity)

    @Query("SELECT * FROM pacientes ORDER BY id DESC")
    fun obtenerPacientes(): Flow<List<PacienteEntity>>

    @Delete
    suspend fun eliminarPaciente(paciente: PacienteEntity)
}
