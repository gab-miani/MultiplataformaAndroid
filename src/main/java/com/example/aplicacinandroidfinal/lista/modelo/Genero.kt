package com.example.aplicacinandroidfinal.lista.modelo

import com.example.aplicacinandroidfinal.lista.datos.ListaTipoVinilo
import com.example.aplicacinandroidfinal.lista.datos.RepositorioTipo

class Genero(
    val nombre: String,
    val descripcion: String,
    val imagen: Int
) {
    val vinilos: RepositorioTipo = ListaTipoVinilo()
}
