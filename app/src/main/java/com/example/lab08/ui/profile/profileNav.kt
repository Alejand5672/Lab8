//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object DestinoProfile

fun RegistrarRutasProfile(
    builder: NavGraphBuilder,
    on_cerrar_sesion: () -> Unit
) {
    builder.composable<DestinoProfile> {
        pantallaProfile(
            nombre = "Luis Alejandro Hernández Márquez",
            carne  = "241424",
            on_cerrar_sesion = on_cerrar_sesion
        )
    }
}
