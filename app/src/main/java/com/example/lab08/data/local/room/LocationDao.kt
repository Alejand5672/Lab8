//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface LocationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(lista: List<LocationEntity>)

    @Query("SELECT * FROM locations")
    suspend fun obtenerTodos(): List<LocationEntity>

    @Query("SELECT * FROM locations WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): LocationEntity?

    @Query("SELECT COUNT(*) FROM locations")
    suspend fun contar(): Int

    @Query("DELETE FROM locations")
    suspend fun borrarTodo()
}
