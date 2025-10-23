//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab08.ui.compartido.ErrorView
import com.example.lab08.ui.compartido.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaLocationsDetails(
    id_location: Int,          // se mantiene por compatibilidad
    on_back: () -> Unit,
    owner: ViewModelStoreOwner? = null
) {
    // MUY IMPORTANTE: usar owner para que el VM reciba el SavedStateHandle del backStack
    val vm: LocationsDetailViewModel =
        if (owner != null) viewModel(viewModelStoreOwner = owner) else viewModel()

    val ui = vm.estado.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Location Details") },
                navigationIcon = {
                    IconButton(onClick = on_back) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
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
            ui.isLoading -> LoadingView("Cargando detalle…", Modifier.padding(padding))
            ui.hasError  -> ErrorView(ui.message.ifEmpty { "Error al obtener detalle." }, vm::reintentar, Modifier.padding(padding))
            else -> {
                val loc = ui.data!!
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(loc.name, style = MaterialTheme.typography.titleLarge)
                    Text("ID: ${loc.id}")
                    Text("Type: ${loc.type}")
                    Text("Dimension: ${loc.dimension}")
                }
            }
        }
    }
}
