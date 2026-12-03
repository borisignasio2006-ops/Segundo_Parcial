package com.example.segundo_parcial.data.repository

import com.example.segundo_parcial.data.mapper.toDomain
import com.example.segundo_parcial.data.mapper.toDomainList
import com.example.segundo_parcial.data.remote.ClimaApiService
import com.example.segundo_parcial.data.remote.PerrosApiService
import com.example.segundo_parcial.domain.RecomendadorDePaseo
import com.example.segundo_parcial.domain.model.ResumenPaseo
import com.example.segundo_parcial.domain.repository.ClimaPaseoRepository
import com.example.segundo_parcial.util.Resultado
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Implementación concreta del Repositorio 1 (Clima y Paseo).
 *
 * Se conecta a la API 1 (Open-Meteo) y a la API 2 (Dog CEO) en paralelo.
 * NO utiliza base de datos.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Coordina las llamadas de clima y perros para generar la recomendación de paseo.
 * - L (Liskov Substitution): Respeta el contrato abstracto de [ClimaPaseoRepository].
 * - D (Dependency Inversion): Recibe las dependencias de red por constructor.
 *
 * @property climaApi Servicio de Retrofit para consultar el clima.
 * @property perrosApi Servicio de Retrofit para consultar las razas de perros.
 * @property recomendador Componente con la lógica pura de recomendación de paseo.
 */
class ClimaPaseoRepositoryImpl(
    private val climaApi: ClimaApiService,
    private val perrosApi: PerrosApiService,
    private val recomendador: RecomendadorDePaseo = RecomendadorDePaseo()
) : ClimaPaseoRepository {

    override suspend fun obtenerResumenPaseo(): Resultado<ResumenPaseo> {
        return try {
            coroutineScope {
                val climaDeferred = async { climaApi.obtenerClimaActual() }
                val perrosDeferred = async { perrosApi.obtenerTodasLasRazas() }

                val climaDto = climaDeferred.await()
                val perrosDto = perrosDeferred.await()

                val clima = climaDto.toDomain()
                val razas = perrosDto.toDomainList()

                val resumen = recomendador.evaluarPaseo(clima, razas)
                Resultado.Exito(resumen)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Resultado.Error("No hay conexión a internet. Verifique su red.")
        } catch (e: HttpException) {
            Resultado.Error("El servidor respondió con un error (código ${e.code()}).")
        } catch (e: Exception) {
            Resultado.Error("Error al obtener el resumen de paseo: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }
}
