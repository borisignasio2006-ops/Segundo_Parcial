package com.example.segundo_parcial.data.repository

import com.example.segundo_parcial.data.local.dao.GatoFavoritoDao
import com.example.segundo_parcial.data.local.dao.PerroFavoritoDao
import com.example.segundo_parcial.data.mapper.toDomain
import com.example.segundo_parcial.data.mapper.toDomainList
import com.example.segundo_parcial.data.mapper.toFavoritoEntity
import com.example.segundo_parcial.data.remote.GatosApiService
import com.example.segundo_parcial.data.remote.PerrosApiService
import com.example.segundo_parcial.domain.model.DatoGato
import com.example.segundo_parcial.domain.model.FavoritoGato
import com.example.segundo_parcial.domain.model.FavoritoPerro
import com.example.segundo_parcial.domain.model.RazaPerro
import com.example.segundo_parcial.domain.repository.ConsultaMascotasRepository
import com.example.segundo_parcial.domain.repository.FavoritosMascotasRepository
import com.example.segundo_parcial.util.Resultado
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Implementación concreta del Repositorio 2 (Mascotas y Favoritos).
 *
 * Se conecta a la API 2 (Dog CEO), API 3 (Cat Facts) y a la base de datos local (Room).
 * Implementa dos interfaces segregadas (ISP): [ConsultaMascotasRepository] y [FavoritosMascotasRepository].
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Coordina las fuentes de datos remotas y locales de mascotas.
 * - I (Interface Segregation): Expone dos interfaces pequeñas según la necesidad del cliente.
 * - D (Dependency Inversion): Recibe los servicios Retrofit y DAOs de Room por constructor.
 */
class MascotasRepositoryImpl(
    private val perrosApi: PerrosApiService,
    private val gatosApi: GatosApiService,
    private val perroDao: PerroFavoritoDao,
    private val gatoDao: GatoFavoritoDao
) : ConsultaMascotasRepository, FavoritosMascotasRepository {

    // --- ConsultaMascotasRepository (API 2 y API 3) ---

    override suspend fun obtenerRazasDePerros(): Resultado<List<RazaPerro>> {
        return try {
            val dto = perrosApi.obtenerTodasLasRazas()
            Resultado.Exito(dto.toDomainList())
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Resultado.Error("No hay conexión a internet. Verifique su red.")
        } catch (e: HttpException) {
            Resultado.Error("El servidor respondió con un error (código ${e.code()}).")
        } catch (e: Exception) {
            Resultado.Error("Error al obtener razas de perros: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    override suspend fun obtenerDatosDeGatos(): Resultado<List<DatoGato>> {
        return try {
            val dto = gatosApi.obtenerDatosCuriosos(limite = 10)
            Resultado.Exito(dto.toDomainList())
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Resultado.Error("No hay conexión a internet. Verifique su red.")
        } catch (e: HttpException) {
            Resultado.Error("El servidor respondió con un error (código ${e.code()}).")
        } catch (e: Exception) {
            Resultado.Error("Error al obtener datos de gatos: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    // --- FavoritosMascotasRepository (Base de datos local Room) ---

    override fun observarPerrosFavoritos(): Flow<List<FavoritoPerro>> {
        return perroDao.observarTodos().map { lista ->
            lista.map { it.toDomain() }
        }
    }

    override fun observarGatosFavoritos(): Flow<List<FavoritoGato>> {
        return gatoDao.observarTodos().map { lista ->
            lista.map { it.toDomain() }
        }
    }

    override suspend fun alternarPerroFavorito(raza: RazaPerro) {
        if (perroDao.existe(raza.raza)) {
            perroDao.eliminar(raza.raza)
        } else {
            perroDao.insertar(raza.toFavoritoEntity())
        }
    }

    override suspend fun alternarGatoFavorito(dato: DatoGato) {
        val existente = gatoDao.buscarPorTexto(dato.texto)
        if (existente != null) {
            gatoDao.eliminarPorTexto(dato.texto)
        } else {
            gatoDao.insertar(dato.toFavoritoEntity())
        }
    }

    override suspend fun actualizarNotaPerro(raza: String, nota: String) {
        perroDao.actualizarNota(raza, nota)
    }

    override suspend fun eliminarPerroFavorito(raza: String) {
        perroDao.eliminar(raza)
    }

    override suspend fun eliminarGatoFavorito(id: Long) {
        gatoDao.eliminarPorId(id)
    }
}
