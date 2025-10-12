//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab08.R
import com.example.lab08.data.local.datastore.FuenteDeAjustes
import com.example.lab08.data.repositorios.RepositorioPersonajes
import com.example.lab08.data.repositorios.RepositorioUbicaciones
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun pantallaLogin(
    on_entrar: () -> Unit,
    nombre_y_carne: String,
    modifier: Modifier = Modifier
) {
    val contexto = LocalContext.current
    val ajustes = remember { FuenteDeAjustes(contexto) }
    val estaLogueado by ajustes.estaLogueado.collectAsState(initial = false)

    var nombre by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }
    var error   by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(estaLogueado) {
        if (estaLogueado) on_entrar()
    }

    Box(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.rick_logo),
                contentDescription = "Rick y Morty",
                modifier = Modifier.size(220.dp),
                contentScale = ContentScale.Fit
            )

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth(0.75f)
            )

            val scope = rememberCoroutineScope()
            Button(
                onClick = {
                    if (nombre.isBlank()) {
                        error = "Ingresa tu nombre"
                        return@Button
                    }
                    cargando = true
                    error = null
                    scope.launch {
                        try {
                            ajustes.establecerNombre(nombre)
                            ajustes.establecerLogueado(true)

                            val app = contexto.applicationContext as android.app.Application
                            RepositorioPersonajes(app).sincronizarSiVacio()
                            RepositorioUbicaciones(app).sincronizarSiVacio()

                            delay(4000)
                            on_entrar()
                        } catch (e: Exception) {
                            ajustes.limpiar()
                            error = "No se pudo iniciar sesión"
                        } finally {
                            cargando = false
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(0.75f).height(48.dp)
            ) { Text("Iniciar sesión", fontSize = 16.sp) }

            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error)
            }
        }

        Text(
            text = nombre_y_carne,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelLarge
        )

        if (cargando) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}
