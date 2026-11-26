package com.example.corpalivapp.data.remote

import com.google.gson.annotations.SerializedName
import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

data class IndicadorDto(
    @SerializedName("codigo") val codigo: String? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("unidad_medida") val unidadMedida: String? = null,
    @SerializedName("serie") val serie: List<ValorIndicadorDto>? = null
)

data class ValorIndicadorDto(
    @SerializedName("fecha") val fecha: String? = null,
    @SerializedName("valor") val valor: Double? = null
)

interface IndicadorApiService {
    @GET("api/{codigo}")
    suspend fun getIndicador(@Path("codigo") codigo: String): IndicadorDto
}


object IndicadorRetrofit {

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .build()
    }

    val api: IndicadorApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://mindicador.cl/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IndicadorApiService::class.java)
    }
}