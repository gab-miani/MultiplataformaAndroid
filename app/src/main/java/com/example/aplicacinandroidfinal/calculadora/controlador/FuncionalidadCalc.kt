package com.example.aplicacinandroidfinal.calculadora.controlador

class FuncionalidadCalc {

    var resultado: String = "0"
    var num1 = 0.0
    var operacion = ""
    var nuevoNumero = true
    var hayError = false

    fun pulsarNum(num: String): String {
        resultado = if (nuevoNumero || resultado == "0" || resultado == "Error") {
            nuevoNumero = false
            num
        } else {
            resultado + num
        }
        return resultado
    }

    fun pulsarComa(): String {
        if (nuevoNumero || resultado == "Error") {
            resultado = "0,"
            nuevoNumero = false
        } else if (!resultado.contains(",")) {
            resultado = "$resultado,"
        }
        return resultado
    }

    fun elegirOperacion(op: String): String {
        if (resultado == "Error") return resultado
        num1 = resultado.replace(",", ".").toDoubleOrNull() ?: 0.0
        operacion = op
        nuevoNumero = true
        return resultado
    }

    fun igual(): String {
        if (hayError) return resultado

        val num2 = resultado.replace(",", ".").toDoubleOrNull() ?: 0.0

        if (operacion == ":" && num2 == 0.0) {
            resultado = "Error"
            hayError = true
            nuevoNumero = true
            return resultado
        }

        val resultado1 = when (operacion) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "x" -> num1 * num2
            ":" -> num1 / num2
            else -> num2
        }

        resultado = resultado1.toString().replace(".", ",")
        nuevoNumero = true
        return resultado
    }

    fun borrarUltimo(): String {
        if (hayError || resultado.length <= 1) {
            resultado = "0"
            nuevoNumero = true
            hayError = false
        } else {
            resultado = resultado.substring(0, resultado.length - 1)
        }
        return resultado
    }

    fun limpiar(): String {
        num1 = 0.0
        operacion = ""
        nuevoNumero = true
        hayError = false
        resultado = "0"
        return resultado
    }
}