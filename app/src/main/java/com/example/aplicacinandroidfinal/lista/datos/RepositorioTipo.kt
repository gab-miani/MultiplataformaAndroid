package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

interface RepositorioTipo {
        fun poblar() {

        }
        fun nuevoTipoVinilo(tv: TipoVinilo)
        fun eliminarTipoVinilo(id: Int)
        fun modificarTipoVinilo(id: Int, tv: TipoVinilo)
        fun buscarTipoVinilo(id: Int): TipoVinilo
        fun longitud(): Int
}