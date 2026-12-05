
package com.biomonitor.data.local

import kotlinx.coroutines.flow.Flow

class PacienteRepository(
    private val pacienteDao: PacienteDao
) {

    // Consulta reactiva de pacientes
    val pacientes: Flow<List<PacienteEntity>> =
        pacienteDao.obtenerPacientes()

    // Registrar un paciente
    suspend fun insertarPaciente(
        paciente: PacienteEntity
    ): Long {

        return pacienteDao.insertarPaciente(paciente)
    }

    // Eliminar un paciente
    suspend fun eliminarPaciente(
        paciente: PacienteEntity
    ) {

        pacienteDao.eliminarPaciente(paciente)
    }
}
