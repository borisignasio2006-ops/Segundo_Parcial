package com.example.segundo_parcial.ui.favoritos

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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.segundo_parcial.domain.model.FavoritoGato
import com.example.segundo_parcial.domain.model.FavoritoPerro

/**
 * Pantalla de Favoritos persistidos localmente con Room.
 */
@Composable
fun FavoritosScreen(
    viewModel: FavoritosViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    var perroParaEditarNota by remember { mutableStateOf<FavoritoPerro?>(null) }

    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Favoritos Almacenados (Room)",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (uiState.perrosFavs.isEmpty() && uiState.gatosFavs.isEmpty()) {
                Text(
                    text = "No tienes mascotas ni datos guardados en favoritos.",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 32.dp)
                )
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    if (uiState.perrosFavs.isNotEmpty()) {
                        item {
                            Text(
                                text = "Perros Favoritos (${uiState.perrosFavs.size})",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        items(uiState.perrosFavs, key = { "perro_${it.raza}" }) { perroFav ->
                            ItemFavoritoPerro(
                                favorito = perroFav,
                                onEditarNota = { perroParaEditarNota = perroFav },
                                onEliminar = { viewModel.eliminarPerroFavorito(perroFav.raza) }
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }

                    if (uiState.gatosFavs.isNotEmpty()) {
                        item {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Gatos Favoritos (${uiState.gatosFavs.size})",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        items(uiState.gatosFavs, key = { "gato_${it.id}" }) { gatoFav ->
                            ItemFavoritoGato(
                                favorito = gatoFav,
                                onEliminar = { viewModel.eliminarGatoFavorito(gatoFav.id) }
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }

        // Diálogo para editar nota personal de un perro
        perroParaEditarNota?.let { perro ->
            DialogoEditarNota(
                raza = perro.raza,
                notaActual = perro.nota,
                onGuardar = { nuevaNota ->
                    viewModel.actualizarNotaPerro(perro.raza, nuevaNota)
                    perroParaEditarNota = null
                },
                onDescartar = { perroParaEditarNota = null }
            )
        }
    }
}

@Composable
fun ItemFavoritoPerro(
    favorito: FavoritoPerro,
    onEditarNota: () -> Unit,
    onEliminar: () -> Unit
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
                    text = favorito.raza,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                if (favorito.subrazas.isNotEmpty()) {
                    Text(
                        text = "Subrazas: ${favorito.subrazas.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                val textoNota = if (favorito.nota.isBlank()) "Sin nota personal" else "Nota: ${favorito.nota}"
                Text(
                    text = textoNota,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Row {
                IconButton(onClick = onEditarNota) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar nota",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onEliminar) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun ItemFavoritoGato(
    favorito: FavoritoGato,
    onEliminar: () -> Unit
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
                    text = favorito.texto,
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Longitud: ${favorito.longitud} caracteres",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun DialogoEditarNota(
    raza: String,
    notaActual: String,
    onGuardar: (String) -> Unit,
    onDescartar: () -> Unit
) {
    var textoNota by remember { mutableStateOf(notaActual) }

    AlertDialog(
        onDismissRequest = onDescartar,
        title = { Text(text = "Editar nota para $raza") },
        text = {
            OutlinedTextField(
                value = textoNota,
                onValueChange = { textoNota = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nota personal") },
                singleLine = false
            )
        },
        confirmButton = {
            Button(onClick = { onGuardar(textoNota) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDescartar) {
                Text("Cancelar")
            }
        }
    )
}
