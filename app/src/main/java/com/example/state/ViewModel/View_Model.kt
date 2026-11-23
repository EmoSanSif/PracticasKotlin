package com.example.state.ViewModel

import androidx.lifecycle.ViewModel
import com.example.state.Model.InscripcionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InscripcionViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(InscripcionUiState())

    val uiState: StateFlow<InscripcionUiState> = _uiState.asStateFlow()

    fun actualizarNombre(nuevoNombre: String) {
        _uiState.update { it.copy(nombre = nuevoNombre) }
    }

    fun actualizarCorreo(nuevoCorreo: String) {
        _uiState.update { it.copy(correo = nuevoCorreo) }
    }

    fun actualizarEdad(nuevaEdad: String) {
        _uiState.update { it.copy(edad = nuevaEdad) }
    }

    fun seleccionarTaller(taller: String) {
        _uiState.update { it.copy(tallerSeleccionado = taller) }
    }

    fun cambiarPrivacidad(aceptada: Boolean) {
        _uiState.update { it.copy(privacidadAceptada = aceptada) }
    }

    fun intentarInscripcion() {
        _uiState.update { estadoActual ->
            val puedeAvanzar = estadoActual.formularioValido
            estadoActual.copy(
                intentoEnvio = true,
                pantallaConfirmacion = puedeAvanzar
            )
        }
    }

    fun nuevaInscripcion() {
        // Reinicia absolutamente todo a sus valores iniciales
        _uiState.value = InscripcionUiState()
    }
}