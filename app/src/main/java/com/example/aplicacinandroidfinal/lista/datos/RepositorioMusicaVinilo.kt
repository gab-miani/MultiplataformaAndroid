package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.GeneroVinilo

interface RepositorioMusicaVinilo {
    fun poblar() {

    }

    fun nuevoMusica(gv : GeneroVinilo)

    fun eliminarMusica(id: Int)

    fun modificarMusica(id: Int, gv : GeneroVinilo)

    fun buscarMusica(id: Int) : GeneroVinilo

    fun longitud(): Int
}