package com.example.segundo_parcial.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.segundo_parcial.data.local.entity.PerroFavoritoEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO de Room para operaciones CRUD sobre la tabla perro_favorito.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Acceso a datos SQLite para perros favoritos.
 */
@Dao
interface PerroFavoritoDao {

    @Query("SELECT * FROM perro_favorito ORDER BY fechaGuardado DESC")
    fun observarTodos(): Flow<List<PerroFavoritoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(entidad: PerroFavoritoEntity)

    @Query("UPDATE perro_favorito SET nota = :nota WHERE raza = :raza")
    suspend fun actualizarNota(raza: String, nota: String)

    @Query("DELETE FROM perro_favorito WHERE raza = :raza")
    suspend fun eliminar(raza: String)

    @Query("SELECT EXISTS(SELECT 1 FROM perro_favorito WHERE raza = :raza)")
    suspend fun existe(raza: String): Boolean
}
