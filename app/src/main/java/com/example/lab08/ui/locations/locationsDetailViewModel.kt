//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.lab08.data.Location
import com.example.lab08.data.LocationDb
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LocationDetailViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val db = LocationDb()

    private val _state = MutableStateFlow(UiState<Location>(isLoading = true))
    val state: StateFlow<UiState<Location>> = _state

    private val id: Int by lazy {
        savedStateHandle.get<Int>("id")
            ?: runCatching { savedStateHandle.toRoute<DestinoLocationDetail>().id }.getOrElse {
                Log.e("LocationVM", "No se encontró 'id'. keys=${savedStateHandle.keys()}", it)
                -1
            }
    }

    init {
        Log.d("LocationVM", "init -> keys=${savedStateHandle.keys()} id=$id")
        load()
    }

    fun retry() = load()

    private fun load() {
        viewModelScope.launch {
            if (id < 0) {
                _state.value = UiState(
                    isLoading = false,
                    hasError = true,
                    message = "ID inválido para detalle de ubicación."
                )
                return@launch
            }
            _state.value = UiState(isLoading = true)
            delay(2000)
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                _state.value = UiState(data = db.getLocationById(id))
            } else {
                _state.value = UiState(hasError = true, message = "Error al obtener detalle de ubicación.Intenta de nuevo")
            }
        }
    }
}
