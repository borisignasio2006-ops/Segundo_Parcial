package com.example.segundo_parcial.data.remote

import com.example.segundo_parcial.data.remote.dto.PerrosRespuestaDto
import retrofit2.http.GET

/**
 * Interfaz de Retrofit para consumir la API 2 (Dog CEO).
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Define únicamente la consulta del listado completo de razas de perros.
 */
interface PerrosApiService {

    /**
     * Consulta el diccionario de razas y subrazas de perros de Dog CEO.
     */
    @GET("api/breeds/list/all")
    suspend fun obtenerTodasLasRazas(): PerrosRespuestaDto
}
