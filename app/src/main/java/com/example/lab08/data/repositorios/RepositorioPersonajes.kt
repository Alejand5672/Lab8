package com.example.lab08.data.repositorios

import android.app.Application
import com.example.lab08.data.Character
import com.example.lab08.data.local.room.AppDatabase
import com.example.lab08.data.local.room.aModelo
import com.example.lab08.data.remoto.ApiRick
import com.example.lab08.data.remoto.dto.aEntidad as dtoAEntidad // alias para evitar choques
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RepositorioPersonajes(app: Application) {

    private val dao = AppDatabase.getDatabase(app).characterDao()
    private val api = ApiRick.servicio

    /** OFFLINE FIRST: si Room está vacío => baja de API y persiste */
    suspend fun sincronizarSiVacio() = withContext(Dispatchers.IO) {
        if (dao.contar() == 0) {
            val remotos = api.getPersonajes().results
            dao.insertarTodos(remotos.map { it.dtoAEntidad() })
        }
    }

    /** Lista para UI (siempre desde Room) */
    suspend fun obtenerTodos(): List<Character> = withContext(Dispatchers.IO) {
        dao.obtenerTodos().map { it.aModelo() }
    }

    /** Perfil: primero Room; si no existe, baja de API y persiste */
    suspend fun obtenerPorId(id: Int): Character? = withContext(Dispatchers.IO) {
        val local = dao.obtenerPorId(id)?.aModelo()
        if (local != null) return@withContext local

        runCatching { api.getPersonaje(id) }
            .getOrNull()
            ?.let { dto ->
                dao.insertar(dto.dtoAEntidad())
                dao.obtenerPorId(id)?.aModelo()
            }
    }
}
