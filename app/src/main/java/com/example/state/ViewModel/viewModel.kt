package com.example.state.ViewModel

import androidx.lifecycle.ViewModel
import com.example.state.Model.BibliotecaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BibliotecaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BibliotecaUiState())

    val uiState: StateFlow<BibliotecaUiState> = _uiState.asStateFlow()

    fun registrarEntrada() {
        _uiState.update { estadoActual ->
            if (estadoActual.puedeEntrar) {
                estadoActual.copy(
                    personasActuales = estadoActual.personasActuales + 1,
                    visitasDelDia = estadoActual.visitasDelDia + 1
                )
            } else {
                estadoActual
            }
        }
    }

    fun registrarSalida() {
        _uiState.update { estadoActual ->
            if (estadoActual.puedeSalir) {
                estadoActual.copy(
                    personasActuales = estadoActual.personasActuales - 1
                )
            } else {
                estadoActual
            }
        }
    }

    fun cerrarDia() {
        _uiState.value = BibliotecaUiState() // Reinicia todo a los valores por defecto (0)
    }
}