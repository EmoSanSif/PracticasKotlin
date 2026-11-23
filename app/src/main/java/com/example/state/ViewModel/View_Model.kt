package com.example.state.ViewModel

import androidx.lifecycle.ViewModel
import com.example.state.Model.LecturaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LecturaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LecturaUiState())

    val uiState: StateFlow<LecturaUiState> = _uiState.asStateFlow()

    fun actualizarTamanoLetra(nuevoTamano: Float) {
        _uiState.update { estadoActual ->
            estadoActual.copy(fontSize = nuevoTamano)
        }
    }

    fun actualizarInterlineado(nuevoInterlineado: Float) {
        _uiState.update { estadoActual ->
            estadoActual.copy(lineSpacing = nuevoInterlineado)
        }
    }

    fun cambiarModoOscuro(activado: Boolean) {
        _uiState.update { estadoActual ->
            estadoActual.copy(isDarkMode = activado)
        }
    }

    fun cambiarFuente(usarSerif: Boolean) {
        _uiState.update { estadoActual ->
            estadoActual.copy(isSerif = usarSerif)
        }
    }

    fun restablecerValores() {
        _uiState.value = LecturaUiState()
    }
}