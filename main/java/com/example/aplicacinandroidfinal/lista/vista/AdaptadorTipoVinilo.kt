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

class AdaptadorTipoVinilo(val contexto: Context, val idGenero: Int) :
    RecyclerView.Adapter<AdaptadorTipoVinilo.CreadorItems>() {

    val genero = RepositorioSingleton.instance.generos.buscarGenero(idGenero)
    val lista = genero.vinilos
    val inflador = contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CreadorItems {
        val vista = inflador.inflate(R.layout.activity_tarjeta_tipo_vinilo, parent, false)
        return CreadorItems(vista, contexto, idGenero)
    }

    override fun onBindViewHolder(holder: CreadorItems, position: Int) {
        val vinilo = lista.buscarTipoVinilo(position)
        holder.itemView.findViewById<TextView>(R.id.tarjetaTipoVinilo)
            .text = vinilo.album
        holder.itemView.findViewById<TextView>(R.id.tarjetaArtista)
            .text = vinilo.artista
        holder.itemView.findViewById<TextView>(R.id.tarjetaDescripcionTipo)
            .text = vinilo.descripcion
        val draw = AppCompatResources.getDrawable(contexto, genero.imagen)
        holder.itemView.findViewById<ImageView>(R.id.imageView)
            .setImageDrawable(draw)
    }

    override fun getItemCount(): Int {
        return lista.longitud()
    }

    class CreadorItems(itemView: View, val contexto: Context, val idGenero: Int) :
        RecyclerView.ViewHolder(itemView) {
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base)
            layout.setOnClickListener {
                val intent = Intent(contexto, PantallaVinilo::class.java)
                intent.putExtra(PantallaVinilo.NUMERO_GENERO, idGenero)
                intent.putExtra(PantallaVinilo.NUMERO_VINILO, bindingAdapterPosition)
                contexto.startActivity(intent)
            }
        }
    }
}