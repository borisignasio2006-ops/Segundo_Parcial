package com.example.segundo_parcial.ui.perros

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundo_parcial.domain.model.RazaPerro
import com.example.segundo_parcial.domain.repository.ConsultaMascotasRepository
import com.example.segundo_parcial.domain.repository.FavoritosMascotasRepository
import com.example.segundo_parcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado UI inmutable para la pantalla de Razas de Perros.
 */
data class PerrosUiState(
    val estaCargando: Boolean = true,
    val error: String? = null,
    val razas: List<RazaPerro> = emptyList(),
    val busqueda: String = "",
    val favsSet: Set<String> = emptySet()
)

/**
 * ViewModel encargado de la pantalla de catálogo de Razas de Perros.
 *
 * Cumple con SOLID:
 * - S (Single Responsibility): Gestionar la lista de perros, filtro de búsqueda y estado de favoritos.
 * - D (Dependency Inversion): Depende de las interfaces [ConsultaMascotasRepository] y [FavoritosMascotasRepository].
 */
class PerrosViewModel(
    private val consultaRepo: ConsultaMascotasRepository,
    private val favoritosRepo: FavoritosMascotasRepository
) : ViewModel() {

    private val _busqueda = MutableStateFlow("")
    private val _estaCargando = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)
    private val _razasBase = MutableStateFlow<List<RazaPerro>>(emptyList())

    val uiState: StateFlow<PerrosUiState> = combine(
        _estaCargando,
        _error,
        _razasBase,
        _busqueda,
        favoritosRepo.observarPerrosFavoritos()
    ) { cargando, err, listaRazas, query, favs ->
        val razasFiltradas = if (query.isBlank()) {
            listaRazas
        } else {
            listaRazas.filter { it.raza.contains(query, ignoreCase = true) }
        }
        val conjuntoFavs = favs.map { it.raza }.toSet()
        PerrosUiState(
            estaCargando = cargando,
            error = err,
            razas = razasFiltradas,
            busqueda = query,
            favsSet = conjuntoFavs
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PerrosUiState()
    )

    init {
        cargarRazas()
    }

    fun cargarRazas() {
        _estaCargando.value = true
        _error.value = null
        viewModelScope.launch {
            when (val resultado = consultaRepo.obtenerRazasDePerros()) {
                is Resultado.Exito -> {
                    _razasBase.value = resultado.datos
                    _estaCargando.value = false
                }
                is Resultado.Error -> {
                    _error.value = resultado.mensaje
                    _estaCargando.value = false
                }
            }
        }
    }

    fun actualizarBusqueda(nuevaConsulta: String) {
        _busqueda.update { nuevaConsulta }
    }

    fun alternarFavorito(razaPerro: RazaPerro) {
        viewModelScope.launch {
            favoritosRepo.alternarPerroFavorito(razaPerro)
        }
    }
}
