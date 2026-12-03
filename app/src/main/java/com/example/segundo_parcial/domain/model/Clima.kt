package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que representa la información meteorológica actual.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Representa exclusivamente los datos de clima del dominio.
 *
 * @property temperatura Temperatura en grados Celsius (°C).
 * @property humedad Porcentaje de humedad relativa (%).
 * @property velocidadViento Velocidad del viento en kilómetros por hora (km/h).
 */
data class Clima(
    val temperatura: Double,
    val humedad: Int,
    val velocidadViento: Double
)
