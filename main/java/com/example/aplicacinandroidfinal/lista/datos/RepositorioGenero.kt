package com.example.aplicacinandroidfinal.lista.datos

import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.modelo.Genero
import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

interface RepositorioGenero {

    fun poblar() {
        val rock = Genero("Rock", "Esto es una descripción", R.drawable.rock)
        rock.vinilos.nuevoTipoVinilo(
            TipoVinilo("Abbey Road", "The Beatles", "Esto es una descripción", 5)
        )
        rock.vinilos.nuevoTipoVinilo(
            TipoVinilo("Back in Black", "AC/DC", "Esto es una descripción", 4)
        )
        nuevoGenero(rock)

        val jazz = Genero("Jazz", "Esto es una descripción", R.drawable.jazz)
        jazz.vinilos.nuevoTipoVinilo(
            TipoVinilo("Kaya", "Bob Marley & The Wailers", "Esto es una descripción", 4)
        )
        nuevoGenero(jazz)

        val pop = Genero("Pop", "Esto es una descripción", R.drawable.pop)
        pop.vinilos.nuevoTipoVinilo(
            TipoVinilo("Thriller", "Michael Jackson", "Esto es una descripción", 5)
        )
        nuevoGenero(pop)
    }

    fun nuevoGenero(g: Genero)
    fun eliminarGenero(id: Int)
    fun modificarGenero(id: Int, g: Genero)
    fun buscarGenero(id: Int): Genero
    fun longitud(): Int
}