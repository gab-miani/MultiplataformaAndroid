package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.GeneroVinilo

class ListaMusicaVinilo : RepositorioMusicaVinilo{
    private val listaMusicaVinilo: MutableList<GeneroVinilo> = mutableListOf()
    override fun nuevoMusica(gv: GeneroVinilo) {
        listaMusicaVinilo.add(gv)
    }

    override fun eliminarMusica(id: Int) {
        listaMusicaVinilo.removeAt(id)
    }

    override fun modificarMusica(
        id: Int,
        gv: GeneroVinilo
    ) {
        listaMusicaVinilo[id] = gv
    }

    override fun buscarMusica(id: Int): GeneroVinilo {
        return listaMusicaVinilo[id]
    }

    override fun longitud(): Int {
        return  listaMusicaVinilo.size
    }
}