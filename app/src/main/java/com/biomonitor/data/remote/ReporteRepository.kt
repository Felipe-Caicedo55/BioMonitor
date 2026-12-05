
package com.biomonitor.data.remote

import com.biomonitor.model.Reporte

class ReporteRepository {

    private val api = RetrofitClient.api

    suspend fun obtenerReportes(): List<Reporte> {

        return api.obtenerReportes()
    }

    suspend fun publicarReporte(
        reporte: Reporte
    ): Reporte {

        return api.publicarReporte(reporte)
    }
}
