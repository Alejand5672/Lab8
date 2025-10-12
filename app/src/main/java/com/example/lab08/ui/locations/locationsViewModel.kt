//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.ui.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab08.data.Location
import com.example.lab08.data.repositorios.RepositorioUbicaciones
import com.example.lab08.ui.compartido.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LocationsViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = RepositorioUbicaciones(app)

    private val _estado = MutableStateFlow(UiState<List<Location>>(isLoading = true))
    val estado: StateFlow<UiState<List<Location>>> = _estado

    init { cargar() }
    fun reintentar() = cargar()

    private fun cargar() {
        viewModelScope.launch {
            _estado.value = UiState(isLoading = true)
            delay(4000)
            val dado = (1..10).random()
            if (dado % 2 == 0) {
                repo.sincronizarSiVacio()
                _estado.value = UiState(data = repo.obtenerTodos())
            } else {
                _estado.value = UiState(hasError = true, message = "Error al obtener ubicaciones.")
            }
        }
    }
}
