//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.lab08.data.Location
import com.example.lab08.data.repositorios.RepositorioUbicaciones
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LocationsDetailViewModel(
    app: Application,
    savedState: SavedStateHandle
) : AndroidViewModel(app) {

    private val repo = RepositorioUbicaciones(app)
    private val idUbicacion = savedState.toRoute<DestinoLocationDetail>().id

    private val _estado = MutableStateFlow(UiState<Location>(isLoading = true))
    val estado: StateFlow<UiState<Location>> = _estado

    init { cargar() }
    fun reintentar() = cargar()

    private fun cargar() {
        viewModelScope.launch {
            _estado.value = UiState(isLoading = true)
            delay(2000)
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                val ubicacion = repo.obtenerPorId(idUbicacion)
                if (ubicacion != null) _estado.value = UiState(data = ubicacion)
                else _estado.value = UiState(hasError = true, message = "No existe la ubicación.")
            } else {
                _estado.value = UiState(hasError = true, message = "Error al obtener detalle.")
            }
        }
    }
}
