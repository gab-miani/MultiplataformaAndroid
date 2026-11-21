package com.example.aplicacinandroidfinal.lista.vista

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacinandroidfinal.R
import com.example.aplicacinandroidfinal.lista.datos.RepositorioSingleton

class AdaptadorGenero (val contexto: Context) : RecyclerView.Adapter<AdaptadorGenero.CreadorItems>() {
    val lista = RepositorioSingleton.instance.generos
    val inflador = contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CreadorItems {
        val vista = inflador.inflate(R.layout.activity_tarjeta_tipo_vinilo, parent, false)
        return CreadorItems(vista, contexto)
    }

    override fun onBindViewHolder(holder: CreadorItems, position: Int) {
        val genero = lista.buscarGenero(position)
        holder.itemView.findViewById<TextView>(R.id.tarjetaTipoVinilo)
            .text = genero.nombre
        holder.itemView.findViewById<TextView>(R.id.tarjetaArtista)
            .text = "${genero.vinilos.longitud()} vinilos"
        holder.itemView.findViewById<TextView>(R.id.tarjetaDescripcionTipo)
            .text = genero.descripcion
        val draw = AppCompatResources.getDrawable(contexto, genero.imagen)
        holder.itemView.findViewById<ImageView>(R.id.imageView)
            .setImageDrawable(draw)
    }

    override fun getItemCount(): Int {
        return lista.longitud()
    }

    class CreadorItems(itemView: View, val contexto: Context) : RecyclerView.ViewHolder(itemView) {
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base)
            layout.setOnClickListener {
                val position = bindingAdapterPosition
                val intent = Intent(contexto, PantallaLista::class.java)
                intent.putExtra(PantallaLista.NUMERO_GENERO, position)
                contexto.startActivity(intent)
            }
        }
    }
}