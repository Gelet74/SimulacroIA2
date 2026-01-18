package com.example.simulacroia2

import android.app.Application
import com.example.simulacroia2.datos.ContenedorApp
import com.example.simulacroia2.datos.UsuarioContenedorApp


class SimulacroAplicacion : Application() {
    lateinit var contenedor : ContenedorApp
    override fun onCreate() {
        super.onCreate()
        contenedor = UsuarioContenedorApp()
    }
}