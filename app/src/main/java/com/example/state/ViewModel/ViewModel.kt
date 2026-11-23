package com.example.state.ViewModel

import com.example.state.Model.ResenaUiState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ResenaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ResenaUiState())

    val uiState: StateFlow<ResenaUiState> = _uiState.asStateFlow()

    fun calificarComida(estrellas: Int) {
        _uiState.update { it.copy(califComida = estrellas) }
    }

    fun calificarServicio(estrellas: Int) {
        _uiState.update { it.copy(califServicio = estrellas) }
    }

    fun calificarAmbiente(estrellas: Int) {
        _uiState.update { it.copy(califAmbiente = estrellas) }
    }

    fun actualizarComentario(nuevoTexto: String) {
        _uiState.update { estadoActual ->
            if (nuevoTexto.length <= estadoActual.maxCaracteres) {
                estadoActual.copy(comentario = nuevoTexto)
            } else {
                estadoActual
            }
        }
    }

    fun alternarEtiqueta(etiqueta: String) {
        _uiState.update { estadoActual ->
            val nuevasEtiquetas = if (estadoActual.etiquetasSeleccionadas.contains(etiqueta)) {
                estadoActual.etiquetasSeleccionadas - etiqueta
            } else {
                estadoActual.etiquetasSeleccionadas + etiqueta
            }
            estadoActual.copy(etiquetasSeleccionadas = nuevasEtiquetas)
        }
    }

    fun publicarResena() {
        _uiState.update { estadoActual ->
            if (estadoActual.botonPublicarHabilitado) {
                estadoActual.copy(isPublicado = true)
            } else {
                estadoActual
            }
        }
    }

    fun escribirOtraResena() {
        _uiState.value = ResenaUiState()
    }
}