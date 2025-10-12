//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.repositorios

import android.app.Application
import com.example.lab08.data.Location
import com.example.lab08.data.LocationDb
import com.example.lab08.data.local.room.AppDatabase
import com.example.lab08.data.local.room.aEntidad
import com.example.lab08.data.local.room.aModelo

class RepositorioUbicaciones(app: Application) {

    private val dao = AppDatabase.getDatabase(app).locationDao()

    suspend fun sincronizarSiVacio() {
        if (dao.contar() == 0) {
            val semilla = LocationDb().getAllLocations()
            dao.insertarTodos(semilla.map { it.aEntidad() })
        }
    }

    suspend fun obtenerTodos(): List<Location> =
        dao.obtenerTodos().map { it.aModelo() }

    suspend fun obtenerPorId(id: Int): Location? =
        dao.obtenerPorId(id)?.aModelo()
}
