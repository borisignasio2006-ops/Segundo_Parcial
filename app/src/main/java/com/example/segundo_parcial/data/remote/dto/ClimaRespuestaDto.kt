package com.example.segundo_parcial.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO para deserializar la respuesta JSON del endpoint de clima Open-Meteo.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Encapsula la estructura JSON recibida de Open-Meteo.
 */
data class ClimaRespuestaDto(
    @SerializedName("current")
    val actual: DatosClimaActualDto? = null
)

/**
 * DTO interno que contiene los campos climáticos específicos.
 */
data class DatosClimaActualDto(
    @SerializedName("temperature_2m")
    val temperatura: Double? = null,
    @SerializedName("relative_humidity_2m")
    val humedad: Int? = null,
    @SerializedName("wind_speed_10m")
    val viento: Double? = null
)
