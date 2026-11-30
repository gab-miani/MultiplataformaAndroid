package com.example.aplicacinandroidfinal.conversor.datos

import com.example.aplicacinandroidfinal.conversor.modelo.Divisas

class ConversorControlador private constructor(){
    companion object{
        val instance= ConversorControlador()
    }

    fun convertir (cantidad: Double, origen: Divisas, destino: Divisas):Double{
        val resultado= (cantidad/origen.valor)*destino.valor
        return resultado
    }
}