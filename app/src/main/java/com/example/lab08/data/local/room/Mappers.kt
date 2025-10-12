//Luis Alejandro Hernández Márquez (241424)
// Programación de plataformas moviles
// prof: Juan Carlos Durini

package com.example.lab08.data.local.room

import com.example.lab08.data.Character
import com.example.lab08.data.Location


fun CharacterEntity.aModelo(): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image
)

fun Character.aEntidad(): CharacterEntity = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image
)

fun LocationEntity.aModelo(): Location = Location(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)

fun Location.aEntidad(): LocationEntity = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)
