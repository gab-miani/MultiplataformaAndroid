package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.modelo.Genero
import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

interface RepositorioGenero {
    fun poblar() {
        val rock = Genero("Rock", "",R.drawable.rock)
        rock.vinilos.nuevoTipoVinilo(TipoVinilo("Abbey Road", "The Beatles", ""))
        rock.vinilos.nuevoTipoVinilo(TipoVinilo("Back in Black", "AC/DC", ""))
        nuevoGenero(rock)

        val jazz = Genero("Jazz", "",R.drawable.jazz)
        jazz.vinilos.nuevoTipoVinilo(TipoVinilo("Kaya", "Bob Marley & The Wailers", ""))
        nuevoGenero(jazz)

        val pop = Genero("Pop", "",R.drawable.pop)
        pop.vinilos.nuevoTipoVinilo(TipoVinilo("Thriller", "Michael Jackson", ""))
        nuevoGenero(pop)
    }

    fun nuevoGenero(g: Genero)

    fun eliminarGenero(id: Int)

    fun modificarGenero(id: Int, g: Genero)

    fun buscarGenero(id: Int): Genero

    fun longitud(): Int
}