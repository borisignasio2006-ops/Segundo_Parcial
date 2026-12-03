package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que agrupa la información del clima, la recomendación de paseo y la raza de perro sugerida.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Contiene la combinación resultante del análisis de paseo.
 *
 * @property clima Información meteorológica actual.
 * @property recomendacion Mensaje orientativo para el paseo según las condiciones climáticas.
 * @property razaSugerida Nombre de la raza de perro sugerida para acompañar el paseo.
 */
data class ResumenPaseo(
    val clima: Clima,
    val recomendacion: String,
    val razaSugerida: String
)
