
package com.biomonitor.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PacienteDao {

    // Registrar un nuevo paciente
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarPaciente(
        paciente: PacienteEntity
    ): Long

    // Consultar todos los pacientes
    @Query("SELECT * FROM pacientes ORDER BY id DESC")
    fun obtenerPacientes(): Flow<List<PacienteEntity>>

    // Eliminar un paciente
    @Delete
    suspend fun eliminarPaciente(
        paciente: PacienteEntity
    )
}
