//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini


package com.example.lab08

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize

// Navigation
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

import com.example.lab08.ui.login.DestinoLogin
import com.example.lab08.ui.home.DestinoHome
import com.example.lab08.ui.login.loginGraph
import com.example.lab08.ui.home.homeGraph


// Main que activa todos los archivos
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    val nav = rememberNavController()

                    NavHost(
                        navController = nav,
                        startDestination = com.example.lab08.ui.login.DestinoLogin
                    ) {
                        loginGraph(
                            onContinuar = {
                                nav.navigate(com.example.lab08.ui.home.DestinoHome) {
                                    popUpTo<com.example.lab08.ui.login.DestinoLogin> { inclusive = true }
                                }
                            },
                            nombreYCarne = "Luis Alejandro Hernández  — 241424"
                        )

                        homeGraph(
                            onCerrarSesion = {
                                nav.navigate(com.example.lab08.ui.login.DestinoLogin) {
                                    popUpTo(0) // limpiar back stack
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
