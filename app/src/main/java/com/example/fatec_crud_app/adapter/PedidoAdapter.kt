package com.example.fatec_crud_app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fatec_crud_app.R
import com.example.fatec_crud_app.model.Pedido

class PedidoAdapter(private val lista: List<Pedido>) :
    RecyclerView.Adapter<PedidoAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvId: TextView = itemView.findViewById(R.id.tvId)
        val tvClienteNome: TextView = itemView.findViewById(R.id.tvClienteNome)
        val tvDescricao: TextView = itemView.findViewById(R.id.tvDescricao)
        val tvValor: TextView = itemView.findViewById(R.id.tvValor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pedido, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val p = lista[position]
        holder.tvId.text = "ID: ${p.id}"
        holder.tvClienteNome.text = p.cliente_nome ?: "—"
        holder.tvDescricao.text = p.descricao
        holder.tvValor.text = "R$ ${"%.2f".format(p.valor)}"
    }

    override fun getItemCount() = lista.size
}