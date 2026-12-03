package com.example.segundo_parcial.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.segundo_parcial.data.local.dao.GatoFavoritoDao
import com.example.segundo_parcial.data.local.dao.PerroFavoritoDao
import com.example.segundo_parcial.data.local.entity.GatoFavoritoEntity
import com.example.segundo_parcial.data.local.entity.PerroFavoritoEntity

/**
 * Base de datos principal de Room con patrón Singleton thread-safe.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Administrar el ciclo de vida de la base de datos "explorador.db".
 */
@Database(
    entities = [PerroFavoritoEntity::class, GatoFavoritoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ExploradorDatabase : RoomDatabase() {

    abstract fun perroFavoritoDao(): PerroFavoritoDao
    abstract fun gatoFavoritoDao(): GatoFavoritoDao

    companion object {
        @Volatile
        private var INSTANCIA: ExploradorDatabase? = null

        fun obtenerBaseDatos(context: Context): ExploradorDatabase {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    ExploradorDatabase::class.java,
                    "explorador.db"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}
