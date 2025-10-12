//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.characters

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.lab08.ui.compartido.ErrorView
import com.example.lab08.ui.compartido.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaCharacterDetail(
    id_personaje: Int,
    on_back: () -> Unit,
    owner: NavBackStackEntry
) {
    val vm: CharactersDetailViewModel = viewModel(viewModelStoreOwner = owner)
    val ui = vm.estado.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Character Detail") },
                navigationIcon = {
                    IconButton(onClick = on_back) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        when {
            ui.isLoading -> LoadingView("Cargando perfil…", Modifier.padding(padding))
            ui.hasError  -> ErrorView(
                ui.message.ifEmpty { "Error al obtener perfil. Intenta de nuevo" },
                onRetry = vm::reintentar,
                modifier = Modifier.padding(padding)
            )
            else -> {
                val c = ui.data!!
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (!c.image.isNullOrBlank()) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(c.image)
                                .crossfade(true)
                                .build(),
                            contentDescription = c.name,
                            modifier = Modifier.size(140.dp).clip(CircleShape)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        )
                    }

                    Text(c.name, style = MaterialTheme.typography.titleLarge)

                    Fila("Species", c.species)
                    Fila("Status", c.status)
                    Fila("Gender", c.gender)
                }
            }
        }
    }
}

@Composable
private fun Fila(etiqueta: String, valor: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}
