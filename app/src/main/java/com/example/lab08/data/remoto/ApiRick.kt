package com.example.lab08.data.remoto

import com.example.lab08.data.remoto.dto.PersonajeDto
import com.example.lab08.data.remoto.dto.RespuestaPersonajesDto
import com.example.lab08.data.remoto.dto.RespuestaUbicacionesDto
import com.example.lab08.data.remoto.dto.UbicacionDto
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ServicioRick {

    @GET("character")
    suspend fun getPersonajes(
        @Query("page") page: Int = 1
    ): RespuestaPersonajesDto

    @GET("character/{id}")
    suspend fun getPersonaje(
        @Path("id") id: Int
    ): PersonajeDto

    @GET("location")
    suspend fun getUbicaciones(
        @Query("page") page: Int = 1
    ): RespuestaUbicacionesDto

    @GET("location/{id}")
    suspend fun getUbicacion(
        @Path("id") id: Int
    ): UbicacionDto
}

object ApiRick {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    private val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val http: OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(logger)
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(http)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /** Exponer una sola instancia del servicio */
    val servicio: ServicioRick by lazy { retrofit.create(ServicioRick::class.java) }
}
