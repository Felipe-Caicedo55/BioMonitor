
package com.biomonitor.data.remote

import com.biomonitor.model.Reporte
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ReporteApi {

    @GET("posts")
    suspend fun obtenerReportes(): List<Reporte>

    @POST("posts")
    suspend fun publicarReporte(
        @Body reporte: Reporte
    ): Reporte
}
