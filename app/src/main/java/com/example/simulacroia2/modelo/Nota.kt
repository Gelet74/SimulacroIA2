package com.example.simulacroia2.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Nota(
    @SerialName(value = "titulo")
    val titulo: String,
    @SerialName(value = "contenido")
    val contenido: String,
    @SerialName(value = "compartida")
    val compartida: Boolean
)
