//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.local.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val NOMBRE_ARCHIVO = "ajustes_lab11"
val Context.dataStoreAjustes by preferencesDataStore(name = NOMBRE_ARCHIVO)

private object Claves {
    val ESTA_LOGUEADO = booleanPreferencesKey("esta_logueado")
    val NOMBRE_USUARIO = stringPreferencesKey("nombre_usuario")
}

class FuenteDeAjustes(private val contexto: Context) {

    val estaLogueado: Flow<Boolean> =
        contexto.dataStoreAjustes.data.map { it[Claves.ESTA_LOGUEADO] ?: false }

    val nombreUsuario: Flow<String> =
        contexto.dataStoreAjustes.data.map { it[Claves.NOMBRE_USUARIO] ?: "" }

    suspend fun establecerLogueado(valor: Boolean) {
        contexto.dataStoreAjustes.edit { it[Claves.ESTA_LOGUEADO] = valor }
    }

    suspend fun establecerNombre(nombre: String) {
        contexto.dataStoreAjustes.edit { it[Claves.NOMBRE_USUARIO] = nombre }
    }

    suspend fun limpiar() {
        contexto.dataStoreAjustes.edit {
            it[Claves.ESTA_LOGUEADO] = false
            it[Claves.NOMBRE_USUARIO] = ""
        }
    }
}
