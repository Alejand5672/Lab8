//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

// ui/characters/CharactersDetailViewModel.kt
package com.example.lab08.ui.characters

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.lab08.data.Character
import com.example.lab08.data.repositorios.RepositorioPersonajes
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharactersDetailViewModel(
    app: Application,
    savedState: SavedStateHandle
) : AndroidViewModel(app) {

    private val repo = RepositorioPersonajes(app)
    private val idPersonaje = savedState.toRoute<DestinoCharacterDetail>().id

    private val _estado = MutableStateFlow(UiState<Character>(isLoading = true))
    val estado: StateFlow<UiState<Character>> = _estado

    init { cargar() }

    fun reintentar() = cargar()

    private fun cargar() {
        viewModelScope.launch {
            _estado.value = UiState(isLoading = true)
            delay(2000) // ⏳ Detalle: 2s
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                val personaje = repo.obtenerPorId(idPersonaje)
                if (personaje != null) {
                    _estado.value = UiState(data = personaje)
                } else {
                    _estado.value = UiState(hasError = true, message = "No existe el personaje.")
                }
            } else {
                _estado.value = UiState(hasError = true, message = "Error al cargar el perfil. Intenta de nuevo.")
            }
        }
    }
}
