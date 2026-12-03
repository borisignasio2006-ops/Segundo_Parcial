package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que representa un dato curioso de gato guardado en favoritos.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Representa de forma exclusiva un dato de gato persistido en favoritos.
 *
 * @property id Identificador único en la base de datos local.
 * @property texto Contenido del dato curioso de gato.
 * @property longitud Cantidad de caracteres del texto.
 * @property fechaGuardado Estampa de tiempo en milisegundos cuando fue guardado.
 */
data class FavoritoGato(
    val id: Long,
    val texto: String,
    val longitud: Int,
    val fechaGuardado: Long = System.currentTimeMillis()
)
