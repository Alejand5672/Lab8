//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
data object GraphLocations

@Serializable
data object DestinoLocationsList

@Serializable
data class DestinoLocationDetail(val id: Int)

fun RegistrarRutasLocations(
    builder: NavGraphBuilder,
    nav: NavHostController
) {
    builder.navigation<GraphLocations>(startDestination = DestinoLocationsList) {

        composable<DestinoLocationsList> { back ->
            pantallaLocations(
                on_click_location = { id -> nav.navigate(DestinoLocationDetail(id)) },
                owner = back
            )
        }

        composable<DestinoLocationDetail> { back ->
            val args = back.toRoute<DestinoLocationDetail>()
            pantallaLocationsDetails(
                id_location = args.id,
                on_back = { nav.popBackStack() },
                owner = back
            )
        }
    }
}
