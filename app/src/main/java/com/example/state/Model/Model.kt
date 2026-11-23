package com.example.state.Model

data class LoginUiState(
    val correo: String = "",
    val password: String = "",
    val recordarUsuario: Boolean = false,

    val intentos: Int = 0,
    val mensajeError: String = "",
    val isSesionIniciada: Boolean = false,
    val correoSesionActiva: String = ""
) {
    val maxIntentos: Int
        get() = 3

    val isBotonBloqueado: Boolean
        get() = intentos >= maxIntentos

    val hayError: Boolean
        get() = mensajeError.isNotEmpty()
}