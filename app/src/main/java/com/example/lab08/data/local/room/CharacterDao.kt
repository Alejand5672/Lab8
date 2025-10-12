//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(lista: List<CharacterEntity>)

    @Query("SELECT * FROM characters")
    suspend fun obtenerTodos(): List<CharacterEntity>

    @Query("SELECT * FROM characters WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): CharacterEntity?

    @Query("SELECT COUNT(*) FROM characters")
    suspend fun contar(): Int

    @Query("DELETE FROM characters")
    suspend fun borrarTodo()
}
