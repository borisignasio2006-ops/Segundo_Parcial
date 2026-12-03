package com.example.segundo_parcial.data.remote

import com.example.segundo_parcial.data.remote.dto.GatosRespuestaDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz de Retrofit para consumir la API 3 (Cat Facts).
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Define la consulta de datos curiosos de gatos.
 */
interface GatosApiService {

    /**
     * Consulta una lista de datos curiosos de gatos con límite configurable.
     */
    @GET("facts")
    suspend fun obtenerDatosCuriosos(
        @Query("limit") limite: Int = 10
    ): GatosRespuestaDto
}
