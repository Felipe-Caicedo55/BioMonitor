
package com.biomonitor.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.biomonitor.data.remote.ReporteRepository
import com.biomonitor.model.EstadoRed
import com.biomonitor.model.Reporte
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReporteViewModel : ViewModel() {

    private val repository = ReporteRepository()

    private val _estado =
        MutableStateFlow<EstadoRed>(EstadoRed.Cargando)

    val estado = _estado.asStateFlow()

    private val _titulo = MutableStateFlow("")
    val titulo = _titulo.asStateFlow()

    private val _contenido = MutableStateFlow("")
    val contenido = _contenido.asStateFlow()

    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    private val _enviando = MutableStateFlow(false)
    val enviando = _enviando.asStateFlow()

    private val _ultimoReporte =
        MutableStateFlow<Reporte?>(null)

    val ultimoReporte = _ultimoReporte.asStateFlow()

    init {

        cargarReportes()
    }

    fun actualizarTitulo(valor: String) {

        _titulo.value = valor
    }

    fun actualizarContenido(valor: String) {

        _contenido.value = valor
    }

    // Solicitud GET
    fun cargarReportes() {

        if (_enviando.value) return

        viewModelScope.launch {

            _estado.value = EstadoRed.Cargando

            try {

                val reportes =
                    repository.obtenerReportes()

                _estado.value =
                    EstadoRed.Exito(reportes)

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _estado.value = EstadoRed.Error(
                    "No fue posible consultar los reportes. " +
                            "Verifica tu conexión a Internet."
                )
            }
        }
    }

    // Solicitud POST
    fun publicarReporte() {

        if (_enviando.value) return

        val tituloIngresado = _titulo.value.trim()
        val contenidoIngresado = _contenido.value.trim()

        if (tituloIngresado.isBlank() ||
            contenidoIngresado.isBlank()
        ) {

            _mensaje.value =
                "Completa todos los campos"

            return
        }

        _enviando.value = true

        viewModelScope.launch {

            try {

                val nuevoReporte = Reporte(
                    userId = 1,
                    title = tituloIngresado,
                    body = contenidoIngresado
                )

                val respuesta =
                    repository.publicarReporte(
                        nuevoReporte
                    )

                _ultimoReporte.value = respuesta

                _titulo.value = ""
                _contenido.value = ""

                _mensaje.value =
                    "Reporte enviado correctamente. " +
                            "ID: ${respuesta.id}"

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _mensaje.value =
                    "Error al enviar el reporte. " +
                            "Verifica tu conexión."

            } finally {

                _enviando.value = false
            }
        }
    }

    fun limpiarMensaje() {

        _mensaje.value = ""
    }
}
