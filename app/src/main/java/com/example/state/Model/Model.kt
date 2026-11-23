package com.example.state.Model

import java.util.UUID

data class Gasto(
    val id: String = UUID.randomUUID().toString(),
    val concepto: String,
    val monto: Double,
    val categoria: String
)

data class PresupuestoUiState(
    val ingresoText: String = "4500",
    val listaGastos: List<Gasto> = emptyList(),
    val categoriasDisponibles: List<String> = listOf(
        "Comida", "Transporte", "Renta", "Ocio", "Otros"
    )
) {
    val ingresoMensual: Double
        get() = ingresoText.toDoubleOrNull() ?: 0.0

    val totalGastado: Double
        get() = listaGastos.sumOf { it.monto }

    val saldoDisponible: Double
        get() = ingresoMensual - totalGastado

    val porcentajeUsado: Double
        get() = if (ingresoMensual > 0) (totalGastado / ingresoMensual) else 0.0

    val porcentajeTexto: Int
        get() = (porcentajeUsado * 100).toInt()

    val categoriaMayorGasto: Map.Entry<String, Double>?
        get() = listaGastos
            .groupBy { it.categoria }
            .mapValues { entry -> entry.value.sumOf { it.monto } }
            .maxByOrNull { it.value }

    val mostrarAlerta80: Boolean
        get() = porcentajeTexto >= 80

    val presupuestoExcedido: Boolean
        get() = porcentajeTexto >= 100

    val montoExcedido: Double
        get() = if (presupuestoExcedido) totalGastado - ingresoMensual else 0.0
}