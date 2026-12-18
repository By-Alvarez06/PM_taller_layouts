package com.example.myapplication2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 6. ADAPTADOR (Une los datos de SQLite con el diseño item_medidor.xml)
class MedidorAdapter(private val listaMedidores: ArrayList<Medidor>) : RecyclerView.Adapter<MedidorAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTituloLista: TextView = view.findViewById(R.id.tvTituloLista)
        val tvDetalleLista: TextView = view.findViewById(R.id.tvDetalleLista)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_medidor, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val medidor = listaMedidores[position]

        // Aplicamos el formato de título solicitado: Codigo / Fecha (Ej: 007Bel / 12-12-2026)
        holder.tvTituloLista.text = "${medidor.codigo} / ${medidor.fecha}"

        // Llenamos el resto de información abajo
        holder.tvDetalleLista.text = "Consumo: ${medidor.consumo}m3 | Barrio: ${medidor.barrio}\nGPS: ${medidor.latitud}, ${medidor.longitud}"
    }

    override fun getItemCount(): Int {
        return listaMedidores.size
    }
}
