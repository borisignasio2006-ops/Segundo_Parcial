package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que representa una raza de perro guardada como favorita con nota personal.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Representa únicamente los datos de un perro favorito del usuario.
 *
 * @property raza Nombre de la raza de perro.
 * @property subrazas Lista de subrazas de la raza.
 * @property nota Anotación o comentario personal del usuario.
 * @property fechaGuardado Estampa de tiempo en milisegundos cuando se guardó como favorito.
 */
data class FavoritoPerro(
    val raza: String,
    val subrazas: List<String> = emptyList(),
    val nota: String = "",
    val fechaGuardado: Long = System.currentTimeMillis()
)
