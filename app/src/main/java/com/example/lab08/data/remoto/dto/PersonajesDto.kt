package com.example.lab08.data.remoto.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RespuestaPersonajesDto(
    @SerialName("results") val results: List<PersonajeDto>
)

@Serializable
data class PersonajeDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String? // La API puede traer null en casos raros
)
