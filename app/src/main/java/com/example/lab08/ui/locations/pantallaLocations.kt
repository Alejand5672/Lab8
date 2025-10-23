//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab08.data.Location
import com.example.lab08.ui.compartido.ErrorView
import com.example.lab08.ui.compartido.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaLocations(
    on_click_location: (Int) -> Unit,
    owner: ViewModelStoreOwner? = null
) {
    val vm: LocationsViewModel =
        if (owner != null) viewModel(viewModelStoreOwner = owner) else viewModel()

    val ui = vm.estado.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Locations") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        when {
            ui.isLoading -> LoadingView("Cargando locations…", Modifier.padding(padding))
            ui.hasError  -> ErrorView(
                ui.message.ifEmpty { "Error al obtener locations. Intenta de nuevo." },
                vm::reintentar,
                Modifier.padding(padding)
            )
            else -> {
                val locations = ui.data.orEmpty()
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(locations, key = { it.id }) { loc ->
                        Item_location(loc) { on_click_location(loc.id) }
                        Divider()
                    }
                }
            }
        }
    }
}

@Composable
private fun Item_location(
    location: Location,
    on_click: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(location.name, style = MaterialTheme.typography.titleMedium)
            Text(
                "${location.type} • ${location.dimension}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
