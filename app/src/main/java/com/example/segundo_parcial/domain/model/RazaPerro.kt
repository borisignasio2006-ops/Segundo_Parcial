package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que representa una raza de perro con sus subrazas asociadas.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Contiene únicamente los datos de una raza de perro.
 *
 * @property raza Nombre principal de la raza.
 * @property subrazas Lista de nombres de subrazas asociadas (puede estar vacía).
 */
data class RazaPerro(
    val raza: String,
    val subrazas: List<String> = emptyList()
)
