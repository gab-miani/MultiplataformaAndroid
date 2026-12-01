package com.example.aplicacinandroidfinal.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.calculadora.controlador.FuncionalidadCalc

class Calculadora : AppCompatActivity() {

    val calc = FuncionalidadCalc()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pantalla = findViewById<TextView>(R.id.textView)
        pantalla.text = calc.resultado

        val numeros = listOf(
            R.id.boton0, R.id.boton1, R.id.boton2, R.id.boton3, R.id.boton4,
            R.id.boton5, R.id.boton6, R.id.boton7, R.id.boton8, R.id.boton9
        )
        for (id in numeros) {
            findViewById<Button>(id).setOnClickListener {
                pantalla.text = calc.pulsarNum((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.coma).setOnClickListener { pantalla.text = calc.pulsarComa() }
        findViewById<Button>(R.id.sumar).setOnClickListener {
            pantalla.text = calc.elegirOperacion("+")
        }
        findViewById<Button>(R.id.menos).setOnClickListener {
            pantalla.text = calc.elegirOperacion("-")
        }
        findViewById<Button>(R.id.multiplicar).setOnClickListener {
            pantalla.text = calc.elegirOperacion("x")
        }
        findViewById<Button>(R.id.division).setOnClickListener {
            pantalla.text = calc.elegirOperacion(":")
        }
        findViewById<Button>(R.id.igual).setOnClickListener { pantalla.text = calc.igual() }
        findViewById<Button>(R.id.borrar).setOnClickListener { pantalla.text = calc.borrarUltimo() }
        findViewById<Button>(R.id.borrarTodo).setOnClickListener { pantalla.text = calc.limpiar() }
    }
}