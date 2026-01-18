package com.example.simulacroia2.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Usuario (
    @SerialName(value= "id")
    val id: String="",
    @SerialName(value= "nombre")
    val nombre: String="",
    @SerialName(value= "email")
    val email: String="",
    @SerialName(value= "notas")
    val notas: List<Nota> = emptyList()
)

