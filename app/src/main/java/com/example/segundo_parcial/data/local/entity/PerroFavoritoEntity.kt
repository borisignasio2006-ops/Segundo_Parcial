package com.example.segundo_parcial.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Room para la tabla perro_favorito.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Representa la estructura física de la tabla perro_favorito en SQLite.
 */
@Entity(tableName = "perro_favorito")
data class PerroFavoritoEntity(
    @PrimaryKey
    @ColumnInfo(name = "raza")
    val raza: String,

    @ColumnInfo(name = "subrazas")
    val subrazas: String = "",

    @ColumnInfo(name = "nota")
    val nota: String = "",

    @ColumnInfo(name = "fechaGuardado")
    val fechaGuardado: Long = System.currentTimeMillis()
)
