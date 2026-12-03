package com.example.segundo_parcial.data.remote

import com.example.segundo_parcial.data.remote.dto.ClimaRespuestaDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz de Retrofit para consumir la API 1 (Open-Meteo).
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Define la firma del endpoint de clima actual para La Paz.
 */
interface ClimaApiService {

    /**
     * Consulta las condiciones climáticas actuales de La Paz en Open-Meteo.
     */
    @GET("v1/forecast")
    suspend fun obtenerClimaActual(
        @Query("latitude") latitud: Double = LATITUD_LA_PAZ,
        @Query("longitude") longitud: Double = LONGITUD_LA_PAZ,
        @Query("current") current: String = PARAMETRO_CURRENT,
        @Query("timezone") timezone: String = TIMEZONE_LA_PAZ
    ): ClimaRespuestaDto

    companion object {
        const val LATITUD_LA_PAZ = -16.5
        const val LONGITUD_LA_PAZ = -68.15
        const val PARAMETRO_CURRENT = "temperature_2m,relative_humidity_2m,wind_speed_10m"
        const val TIMEZONE_LA_PAZ = "America/La_Paz"
    }
}
