package com.example.aplicacinandroidfinal.conversor.vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.conversor.datos.ConversorControlador
import com.example.aplicacinandroidfinal.conversor.modelo.Divisas

class PantallaConversor : AppCompatActivity() {
    var origen= Divisas.EURO
    var destino= Divisas.EURO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_conversor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        findViewById<Button>(R.id.btnEuroOrigen).setOnClickListener {
            origen=Divisas.EURO }

        findViewById<Button>(R.id.btnDolarOrigen).setOnClickListener {
            origen= Divisas.DOLAR_AUSTRALIANO }

        findViewById<Button>(R.id.btnYenJpOrigen).setOnClickListener {
            origen=Divisas.YEN_JAPONES }

        findViewById<Button>(R.id.btnEuro).setOnClickListener {
            destino=Divisas.EURO }

        findViewById<Button>(R.id.btnDolar).setOnClickListener {
            destino= Divisas.DOLAR_AUSTRALIANO }

        findViewById<Button>(R.id.btnYenJapones).setOnClickListener {
            destino=Divisas.YEN_JAPONES }

        findViewById<Button>(R.id.btnConvertir).setOnClickListener {
            calcular() }

    }
    fun calcular() {
        val dinero = findViewById<EditText>(R.id.txtCantidad).text.toString()
        val cantidad = dinero.replace(",", ".").toDoubleOrNull()
        if (cantidad != null) {
            val resultado = ConversorControlador.instance.convertir(cantidad, origen, destino)
            findViewById<TextView>(R.id.txtOrigen).text = dinero + " " + origen.simbolo
            findViewById<TextView>(R.id.txtDestino).text =
                resultado.toString() + " " + destino.simbolo
        }
    }
}