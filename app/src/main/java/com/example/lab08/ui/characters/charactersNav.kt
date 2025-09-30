//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.characters

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
data object GraphCharacters

@Serializable
data object DestinoCharactersList

@Serializable
data class DestinoCharacterDetail(val id: Int)

fun RegistrarRutasCharacters(
    builder: NavGraphBuilder,
    nav: NavHostController
) {
    builder.navigation<GraphCharacters>(startDestination = DestinoCharactersList) {
        composable<DestinoCharactersList> {
            pantallaCharacters(
                on_click_personaje = { id -> nav.navigate(DestinoCharacterDetail(id)) }
            )
        }
        composable<DestinoCharacterDetail> { back ->
            val destino = back.toRoute<DestinoCharacterDetail>()
            pantallaCharacterDetail(
                id_personaje = destino.id,
                on_back = { nav.popBackStack() },
                owner = back
            )
        }
    }
}
