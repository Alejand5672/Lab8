//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab08.data.Character
import com.example.lab08.data.CharacterDb
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val db: CharacterDb = CharacterDb()
) : ViewModel() {

    private val _state = MutableStateFlow(UiState<List<Character>>(isLoading = true))
    val state: StateFlow<UiState<List<Character>>> = _state

    init { load() }

    fun retry() = load()

    private fun load() {
        viewModelScope.launch {
            _state.value = UiState(isLoading = true)
            delay(4000)
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                _state.value = UiState(data = db.getAllCharacters())
            } else {
                _state.value = UiState(hasError = true, message = "Error al obtener personajes. Intenta de nuevo.")
            }
        }
    }
}
