package com.example.aplicacinandroidfinal.lista.vista

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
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

    var idGenero: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        idGenero = intent.getIntExtra(NUMERO_GENERO, -1)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbarGenero))

        val recycler = findViewById<RecyclerView>(R.id.lista)
        if (idGenero == -1) {
            recycler.adapter = AdaptadorGenero(this)
        } else {
            recycler.adapter = AdaptadorTipoVinilo(this, idGenero)
        }
        recycler.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        if (idGenero == -1) {
            supportActionBar?.title = "Géneros"
        } else {
            supportActionBar?.title =
                RepositorioSingleton.instance.generos.buscarGenero(idGenero).nombre
        }
        findViewById<RecyclerView>(R.id.lista).adapter?.notifyDataSetChanged()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_lista, menu)
        menu?.findItem(R.id.editarbtn)?.isVisible = (idGenero != -1)
        menu?.findItem(R.id.eliminaarbtn)?.isVisible = (idGenero != -1)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.nuevobtn -> {
                if (idGenero == -1) {
                    nuevoGenero()
                } else {
                    nuevoAlbum()
                }
                true
            }
            R.id.editarbtn -> {
                editarGenero()
                true
            }
            R.id.eliminaarbtn -> {
                eliminarGenero()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Abre el formulario vacío para crear un género
    private fun nuevoGenero() {
        val intent = Intent(this, EditarGenero::class.java)
        startActivity(intent)
    }

    // Abre el formulario con los datos del género actual
    private fun editarGenero() {
        val intent = Intent(this, EditarGenero::class.java)
        intent.putExtra(NUMERO_GENERO, idGenero)
        startActivity(intent)
    }

    // Abre el formulario vacío para crear un álbum en este género
    private fun nuevoAlbum() {
        val intent = Intent(this, EditarActivity::class.java)
        intent.putExtra(PantallaVinilo.NUMERO_GENERO, idGenero)
        startActivity(intent)
    }

    // Elimina el género actual (con todos sus álbumes) y vuelve a la lista de géneros
    private fun eliminarGenero() {
        val generos = RepositorioSingleton.instance.generos
        val nombre = generos.buscarGenero(idGenero).nombre
        generos.eliminarGenero(idGenero)
        Toast.makeText(this, "Género \"$nombre\" eliminado", Toast.LENGTH_SHORT).show()
        finish()
    }
}