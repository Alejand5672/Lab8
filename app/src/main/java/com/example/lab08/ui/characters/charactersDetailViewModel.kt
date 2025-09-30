//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.characters

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.lab08.data.Character
import com.example.lab08.data.CharacterDb
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val db = CharacterDb()

    private val _state = MutableStateFlow(UiState<Character>(isLoading = true))
    val state: StateFlow<UiState<Character>> = _state


    private val id: Int by lazy {
        savedStateHandle.get<Int>("id")
            ?: runCatching { savedStateHandle.toRoute<DestinoCharacterDetail>().id }.getOrElse {
                Log.e("CharacterVM", "No se encontró 'id'. keys=${savedStateHandle.keys()}", it)
                -1
            }
    }

    init {
        Log.d("CharacterVM", "init -> keys=${savedStateHandle.keys()} id=$id")
        load()
    }

    fun retry() = load()

    private fun load() {
        viewModelScope.launch {
            if (id < 0) {
                _state.value = UiState(
                    isLoading = false,
                    hasError = true,
                    message = "ID inválido para detalle de personaje."
                )
                return@launch
            }
            _state.value = UiState(isLoading = true)
            delay(2000)
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                _state.value = UiState(data = db.getCharacterById(id))
            } else {
                _state.value = UiState(hasError = true, message = "Error al obtener perfil. Intenta de nuevo.")
            }
        }
    }
}



