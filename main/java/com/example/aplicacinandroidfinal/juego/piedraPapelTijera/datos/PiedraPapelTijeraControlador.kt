package com.example.aplicacinandroidfinal.juego.piedraPapelTijera.datos

class PiedraPapelTijeraControlador private constructor() {

    companion object {
        val instance = PiedraPapelTijeraControlador()
    }
    var ganada=0
    var perdidas=0


    //1piedra 2papel 3tijera y ya
    fun sacaIA(): Int{
        var jugada= (Math.random()*3).toInt() +1
        return jugada
    }


    fun jugada(usuario:Int, ia: Int): String{
        var texto =""
        if (usuario== ia){
            texto ="Empate"
        }else if((usuario==1&& ia==3 || usuario==2 && ia==1 || usuario==3 &&ia==2)){
            texto ="Ganas"
            ganada++
        }else{
            texto="Pierdes"
            perdidas++
        }
        return texto
    }


}