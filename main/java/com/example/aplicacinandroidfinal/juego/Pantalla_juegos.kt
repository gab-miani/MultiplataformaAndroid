package com.example.aplicacinandroidfinal.juego

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.juego.piedraPapelTijera.vista.PantallaPiedraPapelTijera

class Pantalla_juegos : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_juegos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtTexto)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<ImageButton>(R.id.btnPPT).setOnClickListener {
            val intent = Intent(this, PantallaPiedraPapelTijera::class.java)
            startActivity(intent)
        }
    }
}