package com.example.segundo_parcial.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO para deserializar la respuesta JSON de datos curiosos de gatos de Cat Facts.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Deserializa la lista de datos curiosos enviada por la API.
 */
data class GatosRespuestaDto(
    @SerializedName("data")
    val datos: List<ItemDatoGatoDto>? = null
)

/**
 * DTO interno que representa cada item individual de dato curioso de gato.
 */
data class ItemDatoGatoDto(
    @SerializedName("fact")
    val texto: String? = null,
    @SerializedName("length")
    val longitud: Int? = null
)
