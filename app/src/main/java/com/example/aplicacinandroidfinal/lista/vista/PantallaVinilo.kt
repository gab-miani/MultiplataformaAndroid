package com.example.aplicacinandroidfinal.lista.vista

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton

class PantallaVinilo : AppCompatActivity() {

    companion object {
        const val NUMERO_GENERO = "numero genero"
        const val NUMERO_VINILO = "numero vinilo"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val idGenero = intent.extras?.getInt(NUMERO_GENERO) ?: 0
        val idVinilo = intent.extras?.getInt(NUMERO_VINILO) ?: 0
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_vinilo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        val vinilo = genero.vinilos.buscarTipoVinilo(idVinilo)

        findViewById<TextView>(R.id.textAlbum).text = vinilo.album
        val draw = AppCompatResources.getDrawable(this, genero.imagen)
        findViewById<ImageView>(R.id.iconoGrande).setImageDrawable(draw)
        findViewById<TextView>(R.id.textArtista).text = vinilo.artista
        findViewById<TextView>(R.id.textDescripcion).text = vinilo.descripcion
        findViewById<RatingBar>(R.id.ratingBar).rating = vinilo.opinion.toFloat()
    }
}