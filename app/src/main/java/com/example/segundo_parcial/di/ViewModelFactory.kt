package com.example.segundo_parcial.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.segundo_parcial.ui.clima.ClimaViewModel
import com.example.segundo_parcial.ui.favoritos.FavoritosViewModel
import com.example.segundo_parcial.ui.gatos.GatosViewModel
import com.example.segundo_parcial.ui.perros.PerrosViewModel

/**
 * Fábrica personalizada de ViewModels para inyectar dependencias del [AppContainer].
 *
 * Cumple con SOLID:
 * - D (Dependency Inversion): Permite construir ViewModels inyectándoles interfaces de dominio.
 */
class ViewModelFactory(
    private val appContainer: AppContainer
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(ClimaViewModel::class.java) -> {
                ClimaViewModel(appContainer.climaPaseoRepository) as T
            }
            modelClass.isAssignableFrom(PerrosViewModel::class.java) -> {
                PerrosViewModel(
                    consultaRepo = appContainer.consultaMascotasRepository,
                    favoritosRepo = appContainer.favoritosMascotasRepository
                ) as T
            }
            modelClass.isAssignableFrom(GatosViewModel::class.java) -> {
                GatosViewModel(
                    consultaRepo = appContainer.consultaMascotasRepository,
                    favoritosRepo = appContainer.favoritosMascotasRepository
                ) as T
            }
            modelClass.isAssignableFrom(FavoritosViewModel::class.java) -> {
                FavoritosViewModel(
                    favoritosRepo = appContainer.favoritosMascotasRepository
                ) as T
            }
            else -> throw IllegalArgumentException("ViewModel desaprobado o desconocido: ${modelClass.name}")
        }
    }
}
