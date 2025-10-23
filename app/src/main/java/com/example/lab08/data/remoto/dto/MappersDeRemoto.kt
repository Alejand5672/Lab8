package com.example.lab08.data.remoto.dto

import com.example.lab08.data.local.room.CharacterEntity
import com.example.lab08.data.local.room.LocationEntity

/** Mapea DTO de la API a Entity de Room */
fun PersonajeDto.aEntidad(): CharacterEntity = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image // tu Entity puede ser String? así no hay problema si viene null
)

fun UbicacionDto.aEntidad(): LocationEntity = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)
