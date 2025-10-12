@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)
package com.mexiti.catphotoapp.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://dog.ceo/"

// Configuración de Retrofit con Kotlinx Serialization
private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

// Modelo para parsear el JSON de la API de perros
@Serializable
data class DogApiResponse(
    val message: List<String>,
    val status: String
)

// Servicio de la API
interface DogApiService {
    @GET("api/breeds/image/random/10")
    suspend fun getPhotos(): DogApiResponse
}

// Singleton para usar la API
object DogApi {
    val retrofitService: DogApiService by lazy {
        retrofit.create(DogApiService::class.java)
    }
}
