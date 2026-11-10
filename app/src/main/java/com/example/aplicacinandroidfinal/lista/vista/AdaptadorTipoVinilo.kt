package com.example.aplicacinandroidfinal.lista.vista

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacinandroidfinal.MainActivity
import com.example.aplicacinandroidfinal.R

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
        val personaje = MainActivity.listaPersonajes.buscar(position)
        holder.itemView.findViewById<TextView>(R.id.tarjetaNombre).text = personaje.nombre
    }

}