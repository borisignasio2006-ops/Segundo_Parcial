package com.example.segundo_parcial

import android.app.Application
import com.example.segundo_parcial.di.AppContainer
import com.example.segundo_parcial.di.DefaultAppContainer

/**
 * Clase principal Application que inicializa el contenedor de dependencias al arrancar la app.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Mantener la instancia global de [AppContainer].
 */
class ExploradorApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
