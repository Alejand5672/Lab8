package com.example.lab08.data.remoto.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RespuestaUbicacionesDto(
    @SerialName("results") val results: List<UbicacionDto>
)

@Serializable
data class UbicacionDto(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String
)
