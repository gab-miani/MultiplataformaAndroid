package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

class ListaGeneroVinilo : RepositorioTipo{
    private val lista: MutableList<TipoVinilo> = mutableListOf()

    override fun nuevoTipoVinilo (tv: TipoVinilo)
    {
        lista.add(tv)
    }

    override fun eliminarTipoVinilo (id: Int)
    {
        lista.removeAt(id)
    }

    override fun modificarTipoVinilo(
        id: Int,
        tv: TipoVinilo)
    {
        lista[id] = tv
    }

    override fun buscarTipoVinilo(id: Int): TipoVinilo = lista[id]

    override fun longitud(): Int = lista.size
}