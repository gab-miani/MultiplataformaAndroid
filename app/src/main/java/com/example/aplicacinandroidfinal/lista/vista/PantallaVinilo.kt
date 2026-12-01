package com.example.aplicacinandroidfinal.lista.vista

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton

class PantallaVinilo : AppCompatActivity() {

    companion object {
        const val NUMERO_GENERO = "numero genero"
        const val NUMERO_VINILO = "numero vinilo"
    }

    var idGenero: Int = -1
    var idVinilo: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        idGenero = intent.getIntExtra(NUMERO_GENERO, 0)
        idVinilo = intent.getIntExtra(NUMERO_VINILO, 0)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_vinilo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val barra = findViewById<Toolbar>(R.id.toolbarVinilo)
        setSupportActionBar(barra)
    }

    // Se ejecuta también al volver de editar, así se ven los cambios
    override fun onResume() {
        super.onResume()
        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        val vinilo = genero.vinilos.buscarTipoVinilo(idVinilo)

        findViewById<TextView>(R.id.textAlbum).text = vinilo.album
        val draw = AppCompatResources.getDrawable(this, genero.imagen)
        findViewById<ImageView>(R.id.iconoGrande).setImageDrawable(draw)
        findViewById<TextView>(R.id.textArtista).text = vinilo.artista
        findViewById<TextView>(R.id.textDescripcion).text = vinilo.descripcion
        findViewById<RatingBar>(R.id.ratingBar).rating = vinilo.opinion.toFloat()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_vista_vinilo, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.botonMenuEditar -> {
                val intent = Intent(this, EditarActivity::class.java)
                intent.putExtra(NUMERO_GENERO, idGenero)
                intent.putExtra(NUMERO_VINILO, idVinilo)
                startActivity(intent)
                true
            }
            R.id.botonMenuEliminar -> {
                eliminarAlbum()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Elimina este album y vuleve a la lista de albumes
    private fun eliminarAlbum() {
        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        val album = genero.vinilos.buscarTipoVinilo(idVinilo).album
        genero.vinilos.eliminarTipoVinilo(idVinilo)
        Toast.makeText(this, "Álbum \"$album\" eliminado", Toast.LENGTH_SHORT).show()
        finish()
    }
}