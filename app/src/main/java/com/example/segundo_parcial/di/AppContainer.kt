package com.example.segundo_parcial.di

import android.content.Context
import com.example.segundo_parcial.data.local.ExploradorDatabase
import com.example.segundo_parcial.data.remote.RetrofitClient
import com.example.segundo_parcial.data.repository.ClimaPaseoRepositoryImpl
import com.example.segundo_parcial.data.repository.MascotasRepositoryImpl
import com.example.segundo_parcial.domain.repository.ClimaPaseoRepository
import com.example.segundo_parcial.domain.repository.ConsultaMascotasRepository
import com.example.segundo_parcial.domain.repository.FavoritosMascotasRepository

/**
 * Contenedor manual de inyección de dependencias.
 *
 * Cumple con SOLID:
 * - D (Dependency Inversion): Centraliza la creación e inyección de dependencias de red y Room.
 */
interface AppContainer {
    val climaPaseoRepository: ClimaPaseoRepository
    val consultaMascotasRepository: ConsultaMascotasRepository
    val favoritosMascotasRepository: FavoritosMascotasRepository
}

/**
 * Implementación predeterminada del contenedor de dependencias.
 */
class DefaultAppContainer(private val context: Context) : AppContainer {

    private val database: ExploradorDatabase by lazy {
        ExploradorDatabase.obtenerBaseDatos(context)
    }

    override val climaPaseoRepository: ClimaPaseoRepository by lazy {
        ClimaPaseoRepositoryImpl(
            climaApi = RetrofitClient.climaApiService,
            perrosApi = RetrofitClient.perrosApiService
        )
    }

    private val mascotasRepositoryImpl: MascotasRepositoryImpl by lazy {
        MascotasRepositoryImpl(
            perrosApi = RetrofitClient.perrosApiService,
            gatosApi = RetrofitClient.gatosApiService,
            perroDao = database.perroFavoritoDao(),
            gatoDao = database.gatoFavoritoDao()
        )
    }

    override val consultaMascotasRepository: ConsultaMascotasRepository
        get() = mascotasRepositoryImpl

    override val favoritosMascotasRepository: FavoritosMascotasRepository
        get() = mascotasRepositoryImpl
}
