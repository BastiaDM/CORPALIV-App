package com.example.corpalivapp.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corpalivapp.viewmodel.IndicadorViewModel
import java.util.Locale


@Composable
fun EquivalenciaDolar(
    montoClp: Int,
    modifier: Modifier = Modifier,
    viewModel: IndicadorViewModel = viewModel()
) {
    val dolarActual by viewModel.indicador.collectAsState()
    val errorActual by viewModel.error.collectAsState()

    LaunchedEffect(Unit) { viewModel.cargar() }

    val chile = Locale.forLanguageTag("es-CL")
    val dolar = dolarActual
    val error = errorActual

    val texto = when {
        dolar != null && montoClp > 0 ->
            "Equivale a unos %,.2f USD (dólar observado: %,.2f CLP, %s)"
                .format(chile, montoClp / dolar.valor, dolar.valor, dolar.fecha)

        dolar != null ->
            "Dólar observado: %,.2f CLP (%s)".format(chile, dolar.valor, dolar.fecha)

        error != null -> error

        else -> "Consultando el valor del dólar..."
    }

    Text(
        text = texto,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
    )
}