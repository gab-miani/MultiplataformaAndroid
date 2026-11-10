package com.example.aplicacinandroidfinal.lista.vista

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.ListaTipoVinilo

class PantallaLista : AppCompatActivity() {

    companion object { //Static
        const val NUMERO_GENERO = "numero_genero"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val id = intent.extras?.getInt(NUMERO_GENERO, 0)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base_tarjeta)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



    }


}