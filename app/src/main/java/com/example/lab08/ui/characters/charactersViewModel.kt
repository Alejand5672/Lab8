//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

// ui/characters/CharactersViewModel.kt
package com.example.lab08.ui.characters

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab08.data.Character
import com.example.lab08.data.repositorios.RepositorioPersonajes
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharactersViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = RepositorioPersonajes(app)

    private val _estado = MutableStateFlow(UiState<List<Character>>(isLoading = true))
    val estado: StateFlow<UiState<List<Character>>> = _estado.asStateFlow()

    init { cargar() }

    fun reintentar() = cargar()

    private fun cargar() {
        viewModelScope.launch {
            _estado.value = UiState(isLoading = true)
            delay(4000) // ⏳ Lista: 4s
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                // Offline-first: si Room está vacío, baja API y persiste
                repo.sincronizarSiVacio()
                _estado.value = UiState(data = repo.obtenerTodos())
            } else {
                _estado.value = UiState(hasError = true, message = "Error al obtener personajes. Intenta de nuevo.")
            }
        }
    }
}
