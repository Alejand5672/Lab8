//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

// ui/home/pantallaHome.kt
package com.example.lab08.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

// ============ Tabs (rutas tipadas) ============
@Serializable
data object DestinoTabCharacters

@Serializable
data object DestinoTabLocations

@Serializable
data object DestinoTabProfile

// Representación de cada ítem del BottomBar
private data class ItemBottom(
    val label: String,
    val icon: ImageVector,
    val route: Any
)

@Composable
fun pantallaHome(
    on_cerrar_sesion: () -> Unit
) {
    val navBottom = rememberNavController()

    val items = listOf(
        ItemBottom("Characters", Icons.Filled.Person,        DestinoTabCharacters),
        ItemBottom("Locations",  Icons.Filled.LocationOn,    DestinoTabLocations),
        ItemBottom("Profile",    Icons.Filled.AccountCircle, DestinoTabProfile),
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.95f)
            ) {
                val backEntry by navBottom.currentBackStackEntryAsState()
                val current = backEntry?.destination?.route

                items.forEach { item ->
                    val selected = current == item.route::class.qualifiedName
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navBottom.navigate(item.route) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(DestinoTabCharacters) { saveState = true }
                            }
                        },
                        icon  = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        HomeTabsNavHost(
            navBottom       = navBottom,
            paddingValues   = padding,
            on_cerrar_sesion = on_cerrar_sesion
        )
    }
}

@Composable
private fun HomeTabsNavHost(
    navBottom: NavHostController,
    paddingValues: PaddingValues,
    on_cerrar_sesion: () -> Unit
) {
    NavHost(
        navController = navBottom,
        startDestination = DestinoTabCharacters,
        modifier = Modifier.padding(paddingValues)
    ) {
        // ===== Characters =====
        navigation<DestinoTabCharacters>(
            startDestination = com.example.lab08.ui.characters.GraphCharacters
        ) {
            com.example.lab08.ui.characters.RegistrarRutasCharacters(
                builder = this,
                nav = navBottom
            )
        }

        // ===== Locations =====
        navigation<DestinoTabLocations>(
            startDestination = com.example.lab08.ui.locations.GraphLocations
        ) {
            com.example.lab08.ui.locations.RegistrarRutasLocations(
                builder = this,
                nav = navBottom
            )
        }

        // ===== Profile =====
        navigation<DestinoTabProfile>(
            startDestination = com.example.lab08.ui.profile.DestinoProfile
        ) {
            com.example.lab08.ui.profile.RegistrarRutasProfile(
                builder = this,
                on_cerrar_sesion = on_cerrar_sesion
            )
        }
    }
}
