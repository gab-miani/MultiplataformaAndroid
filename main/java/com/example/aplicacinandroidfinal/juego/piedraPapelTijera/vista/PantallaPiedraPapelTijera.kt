package com.example.aplicacinandroidfinal.juego.piedraPapelTijera.vista


import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.juego.piedraPapelTijera.datos.PiedraPapelTijeraControlador


class PantallaPiedraPapelTijera : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_piedra_papel_tijera)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtTexto)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<ImageButton>(R.id.btnPiedra).setOnClickListener { jugada(1) }
        findViewById<ImageButton>(R.id.btnPapel).setOnClickListener { jugada(2) }
        findViewById<ImageButton>(R.id.btnTijera).setOnClickListener { jugada(3) }


    }
        fun jugada(usuario: Int) {

        val sacaIa = PiedraPapelTijeraControlador.instance.sacaIA()

            val imgIA = findViewById<ImageView>(R.id.imgIA)
            if (sacaIa == 1) {
                imgIA.setImageResource(R.drawable.piedra)
            } else if (sacaIa == 2) {
                imgIA.setImageResource(R.drawable.papel)
            } else {
                imgIA.setImageResource(R.drawable.tijera)
            }

            val imgUsuario = findViewById<ImageView>(R.id.imgUsuario)
            if (usuario == 1) {
                imgUsuario.setImageResource(R.drawable.piedra)
            } else if (usuario == 2) {
                imgUsuario.setImageResource(R.drawable.papel)
            } else {
                imgUsuario.setImageResource(R.drawable.tijera)
            }
            val texto = PiedraPapelTijeraControlador.instance.jugada(usuario, sacaIa)
            val ganadas = PiedraPapelTijeraControlador.instance.ganada
            val perdidas = PiedraPapelTijeraControlador.instance.perdidas

            findViewById<TextView>(R.id.txtTextoPPT).text=texto
            findViewById<TextView>(R.id.txtGanadas).text = "Ganadas: " + ganadas
            findViewById<TextView>(R.id.txtPerdidas).text = "Perdidas: " + perdidas

        }
}