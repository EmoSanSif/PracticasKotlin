package com.example.state.Model

data class InscripcionUiState(
    val nombre: String = "",
    val correo: String = "",
    val edad: String = "",
    val tallerSeleccionado: String = "",
    val privacidadAceptada: Boolean = false,

    val intentoEnvio: Boolean = false,
    val pantallaConfirmacion: Boolean = false,
    val talleresDisponibles: List<String> = listOf("Pintura", "Fotografía", "Guitarra")
) {
    val nombreValido: Boolean
        get() = nombre.trim().length >= 3

    val correoValido: Boolean
        get() = correo.contains("@") && correo.substringAfter("@", "").contains(".")

    val edadNum: Int
        get() = edad.toIntOrNull() ?: 0

    val edadValida: Boolean
        get() = edadNum in 12..99

    val tallerValido: Boolean
        get() = tallerSeleccionado.isNotBlank()

    val formularioValido: Boolean
        get() = nombreValido && correoValido && edadValida && tallerValido && privacidadAceptada

    val mostrarErrorNombre: Boolean get() = intentoEnvio && !nombreValido
    val mostrarErrorCorreo: Boolean get() = intentoEnvio && !correoValido
    val mostrarErrorEdad: Boolean get() = intentoEnvio && !edadValida
    val mostrarErrorTaller: Boolean get() = intentoEnvio && !tallerValido
    val mostrarErrorPrivacidad: Boolean get() = intentoEnvio && !privacidadAceptada
}