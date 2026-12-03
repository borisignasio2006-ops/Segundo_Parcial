package com.example.segundo_parcial.domain.repository

import com.example.segundo_parcial.domain.model.DatoGato
import com.example.segundo_parcial.domain.model.FavoritoGato
import com.example.segundo_parcial.domain.model.FavoritoPerro
import com.example.segundo_parcial.domain.model.RazaPerro
import kotlinx.coroutines.flow.Flow

/**
 * Interfaz segregada (ISP) para la gestión local de favoritos de mascotas en Room.
 *
 * Cumple con los principios SOLID:
 * - I (Interface Segregation): Separa las operaciones de almacenamiento local/favoritos de las consultas remotas.
 * - D (Dependency Inversion): Permite al ViewModel de favoritos operar únicamente con esta interfaz abstracta.
 */
interface FavoritosMascotasRepository {
    /**
     * Observa de forma reactiva el listado de razas de perros guardadas como favoritas.
     */
    fun observarPerrosFavoritos(): Flow<List<FavoritoPerro>>

    /**
     * Observa de forma reactiva el listado de datos de gatos guardados como favoritos.
     */
    fun observarGatosFavoritos(): Flow<List<FavoritoGato>>

    /**
     * Agrega a favoritos si no existe, o lo elimina si ya está guardado.
     */
    suspend fun alternarPerroFavorito(raza: RazaPerro)

    /**
     * Agrega el dato de gato a favoritos si no existe, o lo elimina si ya está guardado.
     */
    suspend fun alternarGatoFavorito(dato: DatoGato)

    /**
     * Actualiza la nota o comentario personal asociado a una raza de perro favorita.
     */
    suspend fun actualizarNotaPerro(raza: String, nota: String)

    /**
     * Elimina una raza de perro de la lista de favoritos.
     */
    suspend fun eliminarPerroFavorito(raza: String)

    /**
     * Elimina un dato curioso de gato de la lista de favoritos mediante su ID.
     */
    suspend fun eliminarGatoFavorito(id: Long)
}
