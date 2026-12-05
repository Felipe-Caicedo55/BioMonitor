
package com.biomonitor.model

sealed interface EstadoRed {

    data object Cargando : EstadoRed

    data class Exito(
        val reportes: List<Reporte>
    ) : EstadoRed

    data class Error(
        val mensaje: String
    ) : EstadoRed
}
