//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

// ui/characters/pantallaCharacters.kt
package com.example.lab08.ui.characters

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.lab08.data.Character
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab08.ui.compartido.ErrorView
import com.example.lab08.ui.compartido.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaCharacters(
    on_click_personaje: (Int) -> Unit,
    owner: ViewModelStoreOwner? = null
) {
    val vm: CharactersViewModel =
        if (owner != null) viewModel(viewModelStoreOwner = owner) else viewModel()
    val ui = vm.estado.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Characters") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        when {
            ui.isLoading -> LoadingView("Cargando personajes…", Modifier.padding(padding))
            ui.hasError  -> ErrorView(ui.message.ifEmpty { "Error al obtener personajes. Intenta de nuevo." }, vm::reintentar, Modifier.padding(padding))
            else -> {
                val personajes = ui.data.orEmpty()
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(personajes, key = { it.id }) { personaje ->
                        Item_personaje(personaje) { on_click_personaje(personaje.id) }
                        Divider()
                    }
                }
            }
        }
    }
}

@Composable
private fun Item_personaje(
    personaje: Character,
    on_click: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!personaje.image.isNullOrBlank()) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(personaje.image)
                    .crossfade(true)
                    .build(),
                contentDescription = personaje.name,
                modifier = Modifier.size(48.dp).clip(CircleShape)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(personaje.name, style = MaterialTheme.typography.titleMedium)
            Text(
                "${personaje.species} - ${personaje.status}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
