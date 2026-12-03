package com.example.segundo_parcial.ui.favoritos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundo_parcial.domain.model.FavoritoGato
import com.example.segundo_parcial.domain.model.FavoritoPerro
import com.example.segundo_parcial.domain.repository.FavoritosMascotasRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Estado UI inmutable para la pantalla de Favoritos de Perros y Gatos.
 */
data class FavoritosUiState(
    val perrosFavs: List<FavoritoPerro> = emptyList(),
    val gatosFavs: List<FavoritoGato> = emptyList()
)

/**
 * ViewModel encargado de la pantalla de Favoritos (lectura reactiva desde Room).
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Gestionar la vista combinada de favoritos de perros y gatos.
 * - D (Dependency Inversion): Depende exclusivamente de [FavoritosMascotasRepository].
 */
class FavoritosViewModel(
    private val favoritosRepo: FavoritosMascotasRepository
) : ViewModel() {

    val uiState: StateFlow<FavoritosUiState> = combine(
        favoritosRepo.observarPerrosFavoritos(),
        favoritosRepo.observarGatosFavoritos()
    ) { perros, gatos ->
        FavoritosUiState(
            perrosFavs = perros,
            gatosFavs = gatos
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FavoritosUiState()
    )

    fun actualizarNotaPerro(raza: String, nuevaNota: String) {
        viewModelScope.launch {
            favoritosRepo.actualizarNotaPerro(raza, nuevaNota)
        }
    }

    fun eliminarPerroFavorito(raza: String) {
        viewModelScope.launch {
            favoritosRepo.eliminarPerroFavorito(raza)
        }
    }

    fun eliminarGatoFavorito(id: Long) {
        viewModelScope.launch {
            favoritosRepo.eliminarGatoFavorito(id)
        }
    }
}
