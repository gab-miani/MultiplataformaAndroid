package com.example.aplicacinandroidfinal.lista.vista

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacinandroidfinal.MainActivity
import com.example.aplicacinandroidfinal.R
import kotlin.jvm.java

class AdaptadorTipoVinilo (val contexto: Context) : RecyclerView.Adapter<AdaptadorTipoVinilo.CreadorItems>() {
    val inflador = contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CreadorItems {
        val vista = inflador.inflate(R.layout.activity_tarjeta_tipo_vinilo, parent, false)
        return CreadorItems(vista, contexto)
    }

    override fun onBindViewHolder(
        holder: CreadorItems,
        position: Int
    ) {
        val vinilo = MainActivity.listaGenero.buscarTipoVinilo(position)

        holder.itemView.findViewById<TextView>(R.id.tarjetaTipoVinilo).text = vinilo.album

        holder.itemView.findViewById<TextView>(R.id.tarjetaArtista)
            .text = vinilo.artista

        holder.itemView.findViewById<TextView>(R.id.tarjetaDescripcionTipo)
            .text = vinilo.descripcion
    }

    override fun getItemCount(): Int {
        return MainActivity.listaGenero.longitud()
    }

    class CreadorItems(ItemView: View, val contexto2: Context) : RecyclerView.ViewHolder(ItemView) {
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base_tarjeta)
            layout.setOnClickListener {
                val posicion = bindingAdapterPosition
                val intent = Intent(contexto2, PantallaLista::class.java)
                intent.putExtra("numero género", posicion)
                contexto2.startActivity(intent)
            }
        }
    }
}