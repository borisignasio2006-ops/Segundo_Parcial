package com.example.segundo_parcial.data.mapper

import com.example.segundo_parcial.data.local.entity.GatoFavoritoEntity
import com.example.segundo_parcial.data.local.entity.PerroFavoritoEntity
import com.example.segundo_parcial.data.remote.dto.ClimaRespuestaDto
import com.example.segundo_parcial.data.remote.dto.GatosRespuestaDto
import com.example.segundo_parcial.data.remote.dto.PerrosRespuestaDto
import com.example.segundo_parcial.domain.model.Clima
import com.example.segundo_parcial.domain.model.DatoGato
import com.example.segundo_parcial.domain.model.FavoritoGato
import com.example.segundo_parcial.domain.model.FavoritoPerro
import com.example.segundo_parcial.domain.model.RazaPerro

/**
 * Funciones de extensión para transformar DTOs remotos y Entidades Room a modelos de dominio inmutables.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Contiene exclusivamente la lógica de mapeo entre capas de datos y dominio.
 */

/**
 * Mapea [ClimaRespuestaDto] a [Clima].
 */
fun ClimaRespuestaDto.toDomain(): Clima {
    val actual = this.actual
    return Clima(
        temperatura = actual?.temperatura ?: 0.0,
        humedad = actual?.humedad ?: 0,
        velocidadViento = actual?.viento ?: 0.0
    )
}

/**
 * Mapea [PerrosRespuestaDto] a una lista ordenada alfabéticamente de [RazaPerro].
 */
fun PerrosRespuestaDto.toDomainList(): List<RazaPerro> {
    val mapa = this.mensaje ?: emptyMap()
    return mapa.map { (raza, subrazas) ->
        RazaPerro(
            raza = raza.lowercase().replaceFirstChar { it.uppercase() },
            subrazas = subrazas.map { it.lowercase().replaceFirstChar { c -> c.uppercase() } }
        )
    }.sortedBy { it.raza }
}

/**
 * Mapea [GatosRespuestaDto] a una lista de [DatoGato].
 */
fun GatosRespuestaDto.toDomainList(): List<DatoGato> {
    val items = this.datos ?: emptyList()
    return items.mapIndexed { index, item ->
        val textoLimpio = item.texto.orEmpty().trim()
        DatoGato(
            id = index.toLong() + 1L,
            texto = textoLimpio,
            longitud = item.longitud ?: textoLimpio.length
        )
    }
}

// --- Mapeadores de Base de Datos Local (Entity <-> Dominio) ---

fun PerroFavoritoEntity.toDomain(): FavoritoPerro {
    val subrazasLista = if (this.subrazas.isBlank()) emptyList() else this.subrazas.split(",").map { it.trim() }
    return FavoritoPerro(
        raza = this.raza,
        subrazas = subrazasLista,
        nota = this.nota,
        fechaGuardado = this.fechaGuardado
    )
}

fun RazaPerro.toFavoritoEntity(nota: String = ""): PerroFavoritoEntity {
    return PerroFavoritoEntity(
        raza = this.raza,
        subrazas = this.subrazas.joinToString(","),
        nota = nota,
        fechaGuardado = System.currentTimeMillis()
    )
}

fun GatoFavoritoEntity.toDomain(): FavoritoGato {
    return FavoritoGato(
        id = this.id,
        texto = this.texto,
        longitud = this.longitud,
        fechaGuardado = this.fechaGuardado
    )
}

fun DatoGato.toFavoritoEntity(): GatoFavoritoEntity {
    return GatoFavoritoEntity(
        texto = this.texto,
        longitud = this.longitud,
        fechaGuardado = System.currentTimeMillis()
    )
}
