
package com.biomonitor.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.biomonitor.data.local.AppDatabase
import com.biomonitor.data.local.PacienteEntity
import com.biomonitor.data.local.PacienteRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacienteViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = PacienteRepository(
        AppDatabase.obtenerInstancia(application)
            .pacienteDao()
    )

    // Lista reactiva de pacientes
    val pacientes = repository.pacientes.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Estados del formulario
    private val _nombre = MutableStateFlow("")
    val nombre = _nombre.asStateFlow()

    private val _documento = MutableStateFlow("")
    val documento = _documento.asStateFlow()

    private val _edad = MutableStateFlow("")
    val edad = _edad.asStateFlow()

    // Mensajes para el usuario
    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    private val _guardando = MutableStateFlow(false)
    val guardando = _guardando.asStateFlow()

    fun actualizarNombre(valor: String) {

        _nombre.value = valor
    }

    fun actualizarDocumento(valor: String) {

        _documento.value = valor
    }

    fun actualizarEdad(valor: String) {

        _edad.value = valor
    }

    // Registrar un nuevo paciente
    fun registrarPaciente() {

        if (_guardando.value) return

        val nombreIngresado = _nombre.value.trim()
        val documentoIngresado = _documento.value.trim()
        val edadIngresada = _edad.value.toIntOrNull()

        // Validacion del nombre
        if (nombreIngresado.isBlank()) {

            _mensaje.value = "Ingresa el nombre del paciente"
            return
        }

        // Validacion del documento
        if (documentoIngresado.isBlank()) {

            _mensaje.value = "Ingresa el documento"
            return
        }

        // Validacion de la edad
        if (edadIngresada == null ||
            edadIngresada !in 0..120
        ) {

            _mensaje.value = "Ingresa una edad válida"
            return
        }

        val paciente = PacienteEntity(
            nombre = nombreIngresado,
            documento = documentoIngresado,
            edad = edadIngresada
        )

        _guardando.value = true

        viewModelScope.launch {

            try {

                val resultado =
                    repository.insertarPaciente(paciente)

                if (resultado == -1L) {

                    _mensaje.value =
                        "El documento ya está registrado"

                } else {

                    _mensaje.value =
                        "Paciente registrado correctamente"

                    limpiarFormulario()
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _mensaje.value =
                    "Error al registrar el paciente"

            } finally {

                _guardando.value = false
            }
        }
    }

    // Eliminar un paciente
    fun eliminarPaciente(paciente: PacienteEntity) {

        viewModelScope.launch {

            try {

                repository.eliminarPaciente(paciente)

                _mensaje.value =
                    "Paciente eliminado correctamente"

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _mensaje.value =
                    "Error al eliminar el paciente"
            }
        }
    }

    // Limpiar los campos del formulario
    private fun limpiarFormulario() {

        _nombre.value = ""
        _documento.value = ""
        _edad.value = ""
    }

    fun limpiarMensaje() {

        _mensaje.value = ""
    }
}
