package com.example.segundo_parcial.util

/**
 * Clase sellada genérica para representar el resultado de una operación.
 *
 * Cumple con el principio SOLID:
 * - O (Open/Closed): Permite manejar diferentes tipos de resultado (Éxito o Error) sin modificar la jerarquía.
 *
 * @param T Tipo de dato retornado en caso de éxito.
 */
sealed class Resultado<out T> {
    /**
     * Representa un resultado exitoso que contiene datos.
     *
     * @property datos Contenido retornado por la operación.
     */
    data class Exito<out T>(val datos: T) : Resultado<T>()

    /**
     * Representa un resultado fallido que contiene un mensaje descriptivo de error.
     *
     * @property mensaje Texto explicativo del error ocurrido.
     */
    data class Error(val mensaje: String) : Resultado<Nothing>()
}
