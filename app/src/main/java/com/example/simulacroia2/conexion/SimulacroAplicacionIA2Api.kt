package com.example.simulacroia2.conexion

import com.example.simulacroia2.modelo.Usuario
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface SimulacroAplicacionIAApi {

    @GET(value= "usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>

    @POST(value = "usuarios")
    suspend fun insertarUsuario (
        @Body usuario: Usuario
    ): Usuario

    @PUT (value = "usuarios/{id}")
    suspend fun actualizarUsuario(
        @Path (value="id") id:String,
        @Body usuario: Usuario
    ):Usuario

    @DELETE(value = "usuarios/{id}")
    suspend fun eliminarUsuario(
        @Path (value="id") id:String
    ): Usuario
}