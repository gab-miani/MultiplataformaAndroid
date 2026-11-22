package com.example.aplicacinandroidfinal.lista.vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton
import com.example.aplicacinandroidfinal.lista.modelo.Genero

class EditarGenero : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editar_genero)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val idGenero = intent.getIntExtra(PantallaLista.NUMERO_GENERO, -1)
        val generos = RepositorioSingleton.instance.generos

        val nombre = findViewById<EditText>(R.id.editNombreGenero)
        val descripcion = findViewById<EditText>(R.id.editDescripcionGenero)

        if (idGenero != -1) {
            val genero = generos.buscarGenero(idGenero)
            nombre.setText(genero.nombre)
            descripcion.setText(genero.descripcion)
        }

        findViewById<Button>(R.id.bGuardarGenero).setOnClickListener {
            val n = nombre.text.toString()
            if (n.isEmpty()) {
                Toast.makeText(this, "Escribe el nombre del género", Toast.LENGTH_SHORT).show()
            } else {
                if (idGenero == -1) {
                    generos.nuevoGenero(
                        Genero(n, descripcion.text.toString(), R.drawable.ic_launcher_foreground)
                    )
                } else {
                    val genero = generos.buscarGenero(idGenero)
                    genero.nombre = n
                    genero.descripcion = descripcion.text.toString()
                    generos.modificarGenero(idGenero, genero)
                }
                finish()
            }
        }
    }
}