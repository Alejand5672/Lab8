//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.login

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object DestinoLogin

fun NavGraphBuilder.loginGraph(
    onContinuar: () -> Unit,
    nombreYCarne: String
) {
    composable<DestinoLogin> {
        pantallaLogin(
            on_entrar = onContinuar,
            nombre_y_carne = nombreYCarne
        )
    }
}
