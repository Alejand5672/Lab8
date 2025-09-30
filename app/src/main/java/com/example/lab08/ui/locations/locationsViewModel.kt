//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab08.data.Location
import com.example.lab08.data.LocationDb
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LocationsViewModel(
    private val db: LocationDb = LocationDb()
) : ViewModel() {

    private val _state = MutableStateFlow(UiState<List<Location>>(isLoading = true))
    val state: StateFlow<UiState<List<Location>>> = _state

    init { load() }

    fun retry() = load()

    private fun load() {
        viewModelScope.launch {
            _state.value = UiState(isLoading = true)
            delay(4000) // 4s lista
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                _state.value = UiState(data = db.getAllLocations())
            } else {
                _state.value = UiState(hasError = true, message = "Error al obtener ubicaciones.Intenta de nuevo")
            }
        }
    }
}
