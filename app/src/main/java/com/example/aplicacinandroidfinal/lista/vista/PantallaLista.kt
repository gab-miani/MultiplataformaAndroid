package com.example.aplicacinandroidfinal.lista.vista

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton
import com.example.aplicacinandroidfinal.lista.modelo.Genero
import com.example.aplicacinandroidfinal.lista.modelo.TipoVinilo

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
            supportActionBar?.title = "Géneros"
            recycler.adapter = AdaptadorGenero(this)
        } else {
            supportActionBar?.title =
                RepositorioSingleton.instance.generos.buscarGenero(idGenero).nombre
            recycler.adapter = AdaptadorTipoVinilo(this, idGenero)
        }
        recycler.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        findViewById<RecyclerView>(R.id.lista).adapter?.notifyDataSetChanged()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_lista, menu)
        //Editar en genero
        menu?.findItem(R.id.editarbtn)?.isVisible = (idGenero != -1)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.nuevobtn -> {
                if (idGenero == -1) {
                    dialogoNuevoGenero()
                } else {
                    nuevoAlbum()
                }
                true
            }
            R.id.editarbtn -> {
                dialogoEditarGenero()
                true
            }
            R.id.eliminaarbtn -> {
                dialogoEliminarGenero()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun dialogoEliminarGenero() {
        TODO("Not yet implemented")
    }

    private fun dialogoNuevoGenero() {
        val entrada = EditText(this)
        entrada.inputType = InputType.TYPE_CLASS_TEXT
        entrada.isSingleLine = true

        val dialogo = AlertDialog.Builder(this)
            .setTitle("Nuevo género")
            .setMessage("Nombre del género")
            .setView(entrada)
            .setPositiveButton("Aceotar") { d, wb ->
                val nombre = entrada.text.toString()
                if (nombre.isNotEmpty()) {
                    RepositorioSingleton.instance.generos.nuevoGenero(
                        Genero(nombre, "Nuevo género", R.drawable.ic_launcher_foreground)
                    )
                    findViewById<RecyclerView>(R.id.lista).adapter?.notifyDataSetChanged()
                }
            }
            .setNegativeButton("Cancelar", null)
        dialogo.show()
    }

    private fun dialogoEditarGenero() {
        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        val entrada = EditText(this)
        entrada.inputType = InputType.TYPE_CLASS_TEXT
        entrada.isSingleLine = true
        entrada.setText(genero.nombre)

        val dialogo = AlertDialog.Builder(this)
            .setTitle("Editar género")
            .setMessage("Nuevo nombre")
            .setView(entrada)
            .setPositiveButton("OK") { d, wb ->
                val nombre = entrada.text.toString()
                if (nombre.isNotEmpty()) {
                    genero.nombre = nombre
                    supportActionBar?.title = nombre
                }
            }
            .setNegativeButton("Cancelar", null)
        dialogo.show()
    }

    private fun nuevoAlbum() {
        val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
        genero.vinilos.nuevoTipoVinilo(TipoVinilo("Nuevo álbum", "Artista", "Descripción", 0))
        val intent = Intent(this, EditarActivity::class.java)
        intent.putExtra(PantallaVinilo.NUMERO_GENERO, idGenero)
        intent.putExtra(PantallaVinilo.NUMERO_VINILO, genero.vinilos.longitud() - 1)
        startActivity(intent)
    }
}