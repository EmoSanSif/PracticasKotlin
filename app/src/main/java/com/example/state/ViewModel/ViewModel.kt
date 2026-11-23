package com.example.state.ViewModel

import androidx.lifecycle.ViewModel
import com.example.state.Model.Gasto
import com.example.state.Model.PresupuestoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PresupuestoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PresupuestoUiState())

    val uiState: StateFlow<PresupuestoUiState> = _uiState.asStateFlow()

    fun actualizarIngreso(nuevoIngreso: String) {
        _uiState.update { it.copy(ingresoText = nuevoIngreso) }
    }

    fun agregarGasto(nuevoGasto: Gasto) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                listaGastos = estadoActual.listaGastos + nuevoGasto
            )
        }
    }

    fun eliminarGasto(idGasto: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                listaGastos = estadoActual.listaGastos.filterNot { it.id == idGasto }
            )
        }
    }
}