package com.example.segundo_parcial.ui.perros

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.segundo_parcial.domain.model.RazaPerro
import com.example.segundo_parcial.ui.components.IndicadorDeCarga
import com.example.segundo_parcial.ui.components.MensajeDeError

/**
 * Pantalla de consulta de Razas de Perros (API 2).
 */
@Composable
fun PerrosScreen(
    viewModel: PerrosViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(modifier = modifier) { innerPadding ->
        when {
            uiState.estaCargando -> {
                IndicadorDeCarga(
                    mensaje = "Obteniendo razas de perros...",
                    modifier = Modifier.padding(innerPadding)
                )
            }
            uiState.error != null -> {
                MensajeDeError(
                    mensaje = uiState.error.orEmpty(),
                    alReintentar = { viewModel.cargarRazas() },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Catálogo de Razas de Perros",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = uiState.busqueda,
                        onValueChange = { viewModel.actualizarBusqueda(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Buscar raza...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Buscar"
                            )
                        },
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    if (uiState.razas.isEmpty()) {
                        Text(
                            text = "No se encontraron razas que coincidan.",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(top = 24.dp)
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(uiState.razas, key = { it.raza }) { razaPerro ->
                                ItemRazaPerro(
                                    razaPerro = razaPerro,
                                    esFavorito = uiState.favsSet.contains(razaPerro.raza),
                                    onAlternarFavorito = { viewModel.alternarFavorito(razaPerro) }
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ItemRazaPerro(
    razaPerro: RazaPerro,
    esFavorito: Boolean,
    onAlternarFavorito: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = razaPerro.raza,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                val subrazasTexto = if (razaPerro.subrazas.isNotEmpty()) {
                    "Subrazas: ${razaPerro.subrazas.joinToString(", ")}"
                } else {
                    "Sin subrazas especificadas"
                }
                Text(
                    text = subrazasTexto,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(onClick = onAlternarFavorito) {
                Icon(
                    imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorito",
                    tint = if (esFavorito) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
