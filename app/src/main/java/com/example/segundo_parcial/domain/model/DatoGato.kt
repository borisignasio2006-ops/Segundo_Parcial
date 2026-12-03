package com.example.segundo_parcial.domain.model

/**
 * Modelo de dominio que representa un dato curioso sobre gatos.
 *
 * Cumple con el principio SOLID:
 * - S (Single Responsibility): Modela de forma aislada la información de un dato curioso de gato.
 *
 * @property id Identificador único del dato (0 por defecto si proviene de la API remota).
 * @property texto Contenido descriptivo del dato curioso.
 * @property longitud Cantidad de caracteres del texto.
 */
data class DatoGato(
    val id: Long = 0L,
    val texto: String,
    val longitud: Int
)
