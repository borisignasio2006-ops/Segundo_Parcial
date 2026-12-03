package com.example.segundo_parcial.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.segundo_parcial.di.ViewModelFactory
import com.example.segundo_parcial.ui.clima.ClimaScreen
import com.example.segundo_parcial.ui.clima.ClimaViewModel
import com.example.segundo_parcial.ui.favoritos.FavoritosScreen
import com.example.segundo_parcial.ui.favoritos.FavoritosViewModel
import com.example.segundo_parcial.ui.gatos.GatosScreen
import com.example.segundo_parcial.ui.gatos.GatosViewModel
import com.example.segundo_parcial.ui.perros.PerrosScreen
import com.example.segundo_parcial.ui.perros.PerrosViewModel

sealed class DestinoNavegacion(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Clima : DestinoNavegacion("clima", "Clima", Icons.Default.Home)
    object Perros : DestinoNavegacion("perros", "Perros", Icons.Default.Star)
    object Gatos : DestinoNavegacion("gatos", "Gatos", Icons.Default.Info)
    object Favoritos : DestinoNavegacion("favoritos", "Favoritos", Icons.Default.Favorite)
}

/**
 * Componente principal de Navegación con Scaffold y barra inferior.
 */
@Composable
fun AppNavigation(
    viewModelFactory: ViewModelFactory,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val destinos = listOf(
        DestinoNavegacion.Clima,
        DestinoNavegacion.Perros,
        DestinoNavegacion.Gatos,
        DestinoNavegacion.Favoritos
    )

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val rutaActual = navBackStackEntry?.destination?.route

                destinos.forEach { destino ->
                    NavigationBarItem(
                        selected = rutaActual == destino.ruta,
                        onClick = {
                            navController.navigate(destino.ruta) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(imageVector = destino.icono, contentDescription = destino.titulo) },
                        label = { Text(text = destino.titulo) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = DestinoNavegacion.Clima.ruta,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(DestinoNavegacion.Clima.ruta) {
                val viewModel: ClimaViewModel = viewModel(factory = viewModelFactory)
                ClimaScreen(viewModel = viewModel)
            }
            composable(DestinoNavegacion.Perros.ruta) {
                val viewModel: PerrosViewModel = viewModel(factory = viewModelFactory)
                PerrosScreen(viewModel = viewModel)
            }
            composable(DestinoNavegacion.Gatos.ruta) {
                val viewModel: GatosViewModel = viewModel(factory = viewModelFactory)
                GatosScreen(viewModel = viewModel)
            }
            composable(DestinoNavegacion.Favoritos.ruta) {
                val viewModel: FavoritosViewModel = viewModel(factory = viewModelFactory)
                FavoritosScreen(viewModel = viewModel)
            }
        }
    }
}
