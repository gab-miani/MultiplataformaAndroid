package com.example.aplicacinandroidfinal.lista.datos

class RepositorioSingleton private constructor() {

    companion object {
        val instance = RepositorioSingleton()
    }
    val generos: RepositorioGenero = ListaGeneroVinilo()

    init {
        generos.poblar()
    }
}