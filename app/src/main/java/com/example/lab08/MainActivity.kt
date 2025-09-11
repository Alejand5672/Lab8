// Luis Alejandro Hernandez (241424)
// programacion de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kotlinx.serialization.Serializable


//imports correctos del paquete data de archivos proporcionados
import com.example.lab08.data.Character
import com.example.lab08.data.CharacterDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    App_navegacion()
                }
            }
        }
    }
}

// rutas de @Serializable
@Serializable
data object Login

@Serializable
data object Characters

@Serializable
data class Character_detail(val id: Int)


@Composable
fun App_navegacion() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Login) {

        composable<Login> {
            Pantalla_login(
                on_entrar = {
                    // Ir a Characters y eliminar Login del back stack
                    nav.navigate(Characters) {
                        popUpTo(Login) { inclusive = true }
                    }
                },
                nombre_y_carne = "Luis Alejandro Hernández — carné 241424"
            )
        }

        composable<Characters> {
            Pantalla_characters(
                on_click_personaje = { id ->
                    nav.navigate(Character_detail(id))
                }
            )
        }

        composable<Character_detail> { back_stack ->
            val destino = back_stack.toRoute<Character_detail>()
            Pantalla_character_detail(
                id_personaje = destino.id,
                on_back = { nav.popBackStack() }
            )
        }
    }
}


//pantalla login
@Composable
fun Pantalla_login(
    on_entrar: () -> Unit,
    nombre_y_carne: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize().padding(24.dp)) {

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            //logo ya en drawable
            Image(
                painter = painterResource(id = R.drawable.rick_logo),
                contentDescription = "Rick y Morty",
                modifier = Modifier.size(260.dp),
                contentScale = ContentScale.Fit
            )
            Button(
                onClick = on_entrar,
                modifier = Modifier.fillMaxWidth()
                    .height(48.dp)
            ) { Text("Entrar", fontSize = 16.sp) }
        }

        Text(
            text = nombre_y_carne,
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp)
        )
    }
}

// pantalla de characters
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Pantalla_characters(
    on_click_personaje: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val personajes = remember { CharacterDb().getAllCharacters() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Characters") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3949AB),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
        ) {
            items(
                items = personajes,
                key = { it.id }
            ) { personaje ->
                Item_personaje(personaje) { on_click_personaje(personaje.id) }
                Divider()
            }
        }
    }

    // Back en esta pantalla debe cerrar la app
    BackHandler {
        (context as? Activity)?.finish()
    }
}



@Composable
private fun Item_personaje(
    personaje: Character,
    on_click: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!personaje.image.isNullOrBlank()) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(personaje.image)
                    .crossfade(true)
                    .build(),
                contentDescription = personaje.name,
                modifier = Modifier.size(48.dp).clip(CircleShape)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(personaje.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("${personaje.species} - ${personaje.status}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// pantalla detalles de personaje
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Pantalla_character_detail(
    id_personaje: Int,
    on_back: () -> Unit,
    modifier: Modifier = Modifier
) {
    val personaje = CharacterDb().getCharacterById(id_personaje)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Character Detail") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3949AB),
                    titleContentColor = Color.White
                ),
                navigationIcon = {
                    IconButton(onClick = on_back) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "volver",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { padding ->
        personaje?.let { c ->
            Column(
                modifier = modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (!c.image.isNullOrBlank()) {
                    AsyncImage(
                        model = c.image,
                        contentDescription = c.name,
                        modifier = Modifier.size(140.dp).clip(CircleShape)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer)
                    )
                }

                Text(c.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

                Fila_atributo("Species", c.species)
                Fila_atributo("Status", c.status)
                Fila_atributo("Gender", c.gender)
            }
        } ?: run {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Personaje no encontrado")
            }
        }
    }
}

@Composable
private fun Fila_atributo(etiqueta: String, valor: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, fontWeight = FontWeight.Medium)
    }
}