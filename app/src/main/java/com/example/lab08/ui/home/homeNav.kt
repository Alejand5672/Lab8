//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

// ui/home/homeNav.kt
package com.example.lab08.ui.home

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object DestinoHome

fun NavGraphBuilder.homeGraph(
    onCerrarSesion: () -> Unit
) {
    composable<DestinoHome> {
        pantallaHome(
            on_cerrar_sesion = onCerrarSesion
        )
    }
}
