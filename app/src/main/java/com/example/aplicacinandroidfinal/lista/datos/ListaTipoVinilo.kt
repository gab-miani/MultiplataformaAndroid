package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

class ListaTipoVinilo :RepositorioTipoVinilo {
    private val listaTipoVinilo: MutableList<TipoVinilo> = mutableListOf()
    override fun nuevoTipoVinilo(tv: TipoVinilo) {
        listaTipoVinilo.add(tv)
    }

    override fun eliminarTipoVinilo(id: Int) {
        listaTipoVinilo.removeAt(id)
    }

    override fun modificarTipoVinilo(
        id: Int,
        tv: TipoVinilo
    ) {
        listaTipoVinilo[id] = tv
    }

    override fun buscarTipoVinilo(id: Int): TipoVinilo = listaTipoVinilo[id]

        override fun longitud(): Int {
        return listaTipoVinilo.size
    }

}