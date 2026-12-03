package com.example.segundo_parcial.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad de Room para la tabla gato_favorito.
 *
 * Posee un índice ÚNICO sobre la columna texto para evitar datos de gatos duplicados.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Representa la estructura física de la tabla gato_favorito en SQLite.
 */
@Entity(
    tableName = "gato_favorito",
    indices = [Index(value = ["texto"], unique = true)]
)
data class GatoFavoritoEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0L,

    @ColumnInfo(name = "texto")
    val texto: String,

    @ColumnInfo(name = "longitud")
    val longitud: Int,

    @ColumnInfo(name = "fechaGuardado")
    val fechaGuardado: Long = System.currentTimeMillis()
)
