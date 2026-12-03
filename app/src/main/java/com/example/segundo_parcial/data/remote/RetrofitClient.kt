package com.example.segundo_parcial.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente Singleton de Retrofit que provee instancias configuradas con OkHttpClient compartido.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Centraliza la creación y configuración de los servicios HTTP de Retrofit.
 */
object RetrofitClient {

    private const val BASE_URL_OPEN_METEO = "https://api.open-meteo.com/"
    private const val BASE_URL_DOG_CEO = "https://dog.ceo/"
    private const val BASE_URL_CAT_FACTS = "https://catfact.ninja/"

    private val okHttpClient: OkHttpClient by lazy {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    /**
     * Instancia lazy del servicio de clima (API 1).
     */
    val climaApiService: ClimaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_OPEN_METEO)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ClimaApiService::class.java)
    }

    /**
     * Instancia lazy del servicio de perros (API 2).
     */
    val perrosApiService: PerrosApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_DOG_CEO)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PerrosApiService::class.java)
    }

    /**
     * Instancia lazy del servicio de gatos (API 3).
     */
    val gatosApiService: GatosApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_CAT_FACTS)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GatosApiService::class.java)
    }
}
