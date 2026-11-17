package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.Genero
import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

class ListaGeneroVinilo : RepositorioGenero {
    private val lista: MutableList<Genero> = mutableListOf()

    override fun nuevoGenero(g: Genero) {
        lista.add(g)
    }

    override fun eliminarGenero(id: Int) {
        lista.removeAt(id)
    }

    override fun modificarGenero(
        id: Int,
        g: Genero
    ) {
        lista[id] = g
    }

    override fun buscarGenero(id: Int): Genero {
        return lista[id]
    }

    override fun longitud(): Int {
        return lista.size
    }

}