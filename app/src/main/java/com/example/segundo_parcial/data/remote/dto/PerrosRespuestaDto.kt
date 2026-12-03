package com.example.segundo_parcial.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO para deserializar la respuesta JSON del endpoint de razas de perro Dog CEO.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Encapsula la respuesta del catálogo de razas de perros.
 */
data class PerrosRespuestaDto(
    @SerializedName("message")
    val mensaje: Map<String, List<String>>? = null,
    @SerializedName("status")
    val estado: String? = null
)
