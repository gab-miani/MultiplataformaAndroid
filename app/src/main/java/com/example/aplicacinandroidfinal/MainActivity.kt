package com.example.aplicacinandroidfinal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.calculadora.Calculadora
import com.example.aplicacinandroidfinal.conversor.vista.PantallaConversor
import com.example.aplicacinandroidfinal.juegos.PantallaJuegos
import com.example.aplicacinandroidfinal.lista.vista.PantallaLista

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageButton>(R.id.btnLista).setOnClickListener {
            val intent = Intent(this, PantallaLista::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.btnCalculadora).setOnClickListener {
            val intent = Intent(this, Calculadora::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.btnConversor).setOnClickListener {
            val intent = Intent(this, PantallaConversor::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.btnJuego).setOnClickListener {
            val intent = Intent(this, PantallaJuegos::class.java)
            startActivity(intent)
        }
    }
}