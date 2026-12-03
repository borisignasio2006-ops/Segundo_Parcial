package com.example.segundo_parcial.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.segundo_parcial.data.local.entity.GatoFavoritoEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO de Room para operaciones CRUD sobre la tabla gato_favorito.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Acceso a datos SQLite para gatos favoritos.
 */
@Dao
interface GatoFavoritoDao {

    @Query("SELECT * FROM gato_favorito ORDER BY fechaGuardado DESC")
    fun observarTodos(): Flow<List<GatoFavoritoEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(entidad: GatoFavoritoEntity)

    @Query("DELETE FROM gato_favorito WHERE texto = :texto")
    suspend fun eliminarPorTexto(texto: String)

    @Query("DELETE FROM gato_favorito WHERE id = :id")
    suspend fun eliminarPorId(id: Long)

    @Query("SELECT * FROM gato_favorito WHERE texto = :texto LIMIT 1")
    suspend fun buscarPorTexto(texto: String): GatoFavoritoEntity?
}
