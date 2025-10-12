//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.repositorios

import android.app.Application
import com.example.lab08.data.Character
import com.example.lab08.data.CharacterDb
import com.example.lab08.data.local.room.AppDatabase
import com.example.lab08.data.local.room.aEntidad
import com.example.lab08.data.local.room.aModelo

class RepositorioPersonajes(app: Application) {

    private val dao = AppDatabase.getDatabase(app).characterDao()

    suspend fun sincronizarSiVacio() {
        if (dao.contar() == 0) {
            val semilla = CharacterDb().getAllCharacters()
            dao.insertarTodos(semilla.map { it.aEntidad() })
        }
    }

    suspend fun obtenerTodos(): List<Character> =
        dao.obtenerTodos().map { it.aModelo() }

    suspend fun obtenerPorId(id: Int): Character? =
        dao.obtenerPorId(id)?.aModelo()
}
