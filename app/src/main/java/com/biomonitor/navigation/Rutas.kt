
package com.biomonitor.navigation

sealed class Rutas(
    val ruta: String,
    val titulo: String
) {

    object Sensores : Rutas(
        "sensores",
        "Monitoreo"
    )

    object Pacientes : Rutas(
        "pacientes",
        "Pacientes"
    )

    object Reportes : Rutas(
        "reportes",
        "Reportes"
    )
}
