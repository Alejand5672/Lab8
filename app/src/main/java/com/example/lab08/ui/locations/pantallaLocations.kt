//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab08.data.Location
import com.example.lab08.data.LocationDb

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaLocations(
    on_click_location: (Int) -> Unit
) {
    val locations = remember { LocationDb().getAllLocations() } // datos locales :contentReference[oaicite:4]{index=4}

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
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(locations, key = { it.id }) { loc ->
                ItemLocation(loc) { on_click_location(loc.id) }
                Divider()
            }
        }
    }
}

@Composable
private fun ItemLocation(
    loc: Location,
    on_click: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(16.dp)
    ) {
        Text(loc.name, style = MaterialTheme.typography.titleMedium)
        Text(loc.type, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
