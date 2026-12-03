package com.example.segundo_parcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.segundo_parcial.di.ViewModelFactory
import com.example.segundo_parcial.ui.navigation.AppNavigation
import com.example.segundo_parcial.ui.theme.Segundo_ParcialTheme

/**
 * Actividad principal de la aplicación.
 *
 * Configura la vista con Jetpack Compose enmarcada en el tema del proyecto y la navegación general.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appContainer = (application as ExploradorApplication).container
        val viewModelFactory = ViewModelFactory(appContainer)

        setContent {
            Segundo_ParcialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(viewModelFactory = viewModelFactory)
                }
            }
        }
    }
}
