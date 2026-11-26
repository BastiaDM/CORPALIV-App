package com.example.corpalivapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.corpalivapp.data.repository.Indicador
import com.example.corpalivapp.data.repository.IndicadorRepository
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class IndicadorViewModel(
    private val repository: IndicadorRepository = IndicadorRepository()
) : ViewModel() {

    private val _indicador = MutableStateFlow<Indicador?>(null)
    val indicador: StateFlow<Indicador?> = _indicador.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            try {
                _indicador.value = repository.obtenerDolar()
                _error.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = "Valor del dólar no disponible por ahora."
            }
        }
    }
}