package com.example.aplicacinandroidfinal.lista.vista

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton

class PantallaLista : AppCompatActivity() {

    companion object { //Static
        const val NUMERO_GENERO = "numero_genero"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val id = intent.getIntExtra(NUMERO_GENERO, -1)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recycler = findViewById<RecyclerView>(R.id.lista)
        if (id == -1) {
            // Primera lista: los géneros
            title = "Géneros"
            recycler.adapter = AdaptadorGenero(this)
        } else {
            // Segunda lista: los vinilos de ese género
            title = RepositorioSingleton.instance.generos.buscarGenero(id).nombre
            recycler.adapter = AdaptadorTipoVinilo(this, id)
        }
        recycler.layoutManager = LinearLayoutManager(this)
    }

}