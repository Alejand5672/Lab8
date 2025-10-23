package com.example.lab08.data.local.room

import com.example.lab08.data.Character
import com.example.lab08.data.Location

/** Entity (Room) -> Modelo (dominio) */
fun CharacterEntity.aModelo(): Character = Character(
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
