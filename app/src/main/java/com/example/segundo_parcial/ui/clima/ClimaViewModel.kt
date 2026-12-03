package com.example.segundo_parcial.ui.clima

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundo_parcial.domain.model.ResumenPaseo
import com.example.segundo_parcial.domain.repository.ClimaPaseoRepository
import com.example.segundo_parcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado UI inmutable para la pantalla de Clima y Recomendación de Paseo.
 */
data class ClimaUiState(
    val estaCargando: Boolean = true,
    val error: String? = null,
    val resumenPaseo: ResumenPaseo? = null
)

/**
 * ViewModel encargado de gestionar el estado de la pantalla de Clima.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Gestionar la lógica de presentación del clima de La Paz.
 * - D (Dependency Inversion): Depende exclusivamente de la interfaz [ClimaPaseoRepository].
 */
class ClimaViewModel(
    private val repository: ClimaPaseoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClimaUiState())
    val uiState: StateFlow<ClimaUiState> = _uiState.asStateFlow()

    init {
        cargarClimaYPaseo()
    }

    /**
     * Carga o recarga la información meteorológica y la recomendación de paseo.
     */
    fun cargarClimaYPaseo() {
        _uiState.update { it.copy(estaCargando = true, error = null) }
        viewModelScope.launch {
            when (val resultado = repository.obtenerResumenPaseo()) {
                is Resultado.Exito -> {
                    _uiState.update {
                        it.copy(
                            estaCargando = false,
                            error = null,
                            resumenPaseo = resultado.datos
                        )
                    }
                }
                is Resultado.Error -> {
                    _uiState.update {
                        it.copy(
                            estaCargando = false,
                            error = resultado.mensaje
                        )
                    }
                }
            }
        }
    }
}
