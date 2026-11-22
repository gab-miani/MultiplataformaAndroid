package com.example.aplicacinandroidfinal.lista.vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton

class EditarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtTexto)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val idGenero = intent.getIntExtra(PantallaVinilo.NUMERO_GENERO, 0)
        val idVinilo = intent.getIntExtra(PantallaVinilo.NUMERO_VINILO, 0)
        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        val vinilo = genero.vinilos.buscarTipoVinilo(idVinilo)

        val album = findViewById<EditText>(R.id.editAlbum)
        val artista = findViewById<EditText>(R.id.editArtista)
        val descripcion = findViewById<EditText>(R.id.editDescripcion)
        val rating = findViewById<RatingBar>(R.id.editRating)

        album.setText(vinilo.album)
        artista.setText(vinilo.artista)
        descripcion.setText(vinilo.descripcion)
        rating.rating = vinilo.opinion.toFloat()

        findViewById<Button>(R.id.bGuardar).setOnClickListener {
            vinilo.album = album.text.toString()
            vinilo.artista = artista.text.toString()
            vinilo.descripcion = descripcion.text.toString()
            vinilo.opinion = rating.rating.toInt()
            genero.vinilos.modificarTipoVinilo(idVinilo, vinilo)
            finish()
        }
    }
}