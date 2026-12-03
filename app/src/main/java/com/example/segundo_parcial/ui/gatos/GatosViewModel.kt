package com.example.segundo_parcial.ui.gatos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundo_parcial.domain.model.DatoGato
import com.example.segundo_parcial.domain.repository.ConsultaMascotasRepository
import com.example.segundo_parcial.domain.repository.FavoritosMascotasRepository
import com.example.segundo_parcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Estado UI inmutable para la pantalla de Datos Curiosos de Gatos.
 */
data class GatosUiState(
    val estaCargando: Boolean = true,
    val error: String? = null,
    val datos: List<DatoGato> = emptyList(),
    val favsSet: Set<String> = emptySet()
)

/**
 * ViewModel encargado de gestionar la pantalla de Datos de Gatos.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Administrar el estado de datos curiosos de gatos y la interacción con favoritos.
 * - D (Dependency Inversion): Recibe dependencias por interfaz.
 */
class GatosViewModel(
    private val consultaRepo: ConsultaMascotasRepository,
    private val favoritosRepo: FavoritosMascotasRepository
) : ViewModel() {

    private val _estaCargando = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)
    private val _datosBase = MutableStateFlow<List<DatoGato>>(emptyList())

    val uiState: StateFlow<GatosUiState> = combine(
        _estaCargando,
        _error,
        _datosBase,
        favoritosRepo.observarGatosFavoritos()
    ) { cargando, err, listaGatos, favs ->
        val conjuntoFavsTextos = favs.map { it.texto }.toSet()
        GatosUiState(
            estaCargando = cargando,
            error = err,
            datos = listaGatos,
            favsSet = conjuntoFavsTextos
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = GatosUiState()
    )

    init {
        cargarDatosGatos()
    }

    fun cargarDatosGatos() {
        _estaCargando.value = true
        _error.value = null
        viewModelScope.launch {
            when (val resultado = consultaRepo.obtenerDatosDeGatos()) {
                is Resultado.Exito -> {
                    _datosBase.value = resultado.datos
                    _estaCargando.value = false
                }
                is Resultado.Error -> {
                    _error.value = resultado.mensaje
                    _estaCargando.value = false
                }
            }
        }
    }

    fun alternarFavorito(datoGato: DatoGato) {
        viewModelScope.launch {
            favoritosRepo.alternarGatoFavorito(datoGato)
        }
    }
}
