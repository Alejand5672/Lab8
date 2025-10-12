//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08

import android.app.Application
import com.example.lab08.data.local.datastore.FuenteDeAjustes
import com.example.lab08.data.local.room.AppDatabase

class LabApp : Application() {

    lateinit var baseDeDatos: AppDatabase
        private set

    lateinit var ajustes: FuenteDeAjustes
        private set

    override fun onCreate() {
        super.onCreate()
        baseDeDatos = AppDatabase.getDatabase(this)
        ajustes = FuenteDeAjustes(this)
    }
}
