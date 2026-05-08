package com.example.gerenciadordefrotas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gerenciadordefrotas.R
import com.example.gerenciadordefrotas.model.Veiculo

class VeiculoAdapter(
    private val veiculos: MutableList<Veiculo>,
    private val onItemClick: (Veiculo) -> Unit,
    private val onDeleteClick: (Veiculo) -> Unit // Ensina o adapter a deletar
) : RecyclerView.Adapter<VeiculoAdapter.VeiculoViewHolder>() {

    class VeiculoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textModelo: TextView = itemView.findViewById(R.id.textModelo)
        val textDetalhes: TextView = itemView.findViewById(R.id.textDetalhes)
        val textPlaca: TextView = itemView.findViewById(R.id.textPlaca)
        val btnExcluir: ImageButton = itemView.findViewById(R.id.btnExcluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VeiculoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_veiculo, parent, false)
        return VeiculoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VeiculoViewHolder, position: Int) {
        val veiculo = veiculos[position]
        holder.textModelo.text = veiculo.modelo
        holder.textDetalhes.text = "${veiculo.marca} | Ano: ${veiculo.ano}"
        holder.textPlaca.text = veiculo.placa

        holder.itemView.setOnClickListener { onItemClick(veiculo) }
        holder.btnExcluir.setOnClickListener { onDeleteClick(veiculo) }
    }

    override fun getItemCount(): Int = veiculos.size

    fun adicionarVeiculo(novoVeiculo: Veiculo) {
        veiculos.add(novoVeiculo)
        notifyItemInserted(veiculos.size - 1)
    }

    fun removerVeiculo(veiculo: Veiculo) {
        val position = veiculos.indexOf(veiculo)
        if (position != -1) {
            veiculos.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}