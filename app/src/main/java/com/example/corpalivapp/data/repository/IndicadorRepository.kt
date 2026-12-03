package com.example.corpalivapp.data.repository

import com.example.corpalivapp.data.remote.IndicadorApiService
import com.example.corpalivapp.data.remote.IndicadorRetrofit

// Modelo simple que usa la app: solo lo que necesitamos mostrar.
data class Indicador(
    val nombre: String,
    val valor: Double,
    val fecha: String
)

class IndicadorRepository(
    private val api: IndicadorApiService = IndicadorRetrofit.api
) {

    suspend fun obtenerDolar(): Indicador {
        val respuesta = api.getIndicador("dolar")

        val ultimo = respuesta.serie
            ?.filter { it.valor != null && !it.fecha.isNullOrBlank() }
            ?.maxByOrNull { it.fecha.orEmpty() }

        val valor = ultimo?.valor
            ?: throw IllegalStateException("El servicio no entregó valores.")

        return Indicador(
            nombre = respuesta.nombre ?: "Dólar observado",
            valor = valor,
            fecha = ultimo?.fecha?.take(10).orEmpty()
        )
    }
}