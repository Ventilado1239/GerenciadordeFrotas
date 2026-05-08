package com.example.gerenciadordefrotas.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gerenciadordefrotas.R
import com.example.gerenciadordefrotas.adapter.VeiculoAdapter
import com.example.gerenciadordefrotas.model.Veiculo
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var adapter: VeiculoAdapter

    private val frota = mutableListOf(
        Veiculo(1, "Ranger Limited", "Ford", 2026, "BRA-2026"),
        Veiculo(2, "Jimny 4SPORT", "Suzuki", 2012, "SUZ-4444"),
        Veiculo(3, "J3", "Jac", 2014, "JAC-1234")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewVeiculos)
        val fabAdicionar = view.findViewById<FloatingActionButton>(R.id.fabAdicionar)

        recyclerView.layoutManager = LinearLayoutManager(context)

        // Configura o Adapter com o Clique e o Excluir
        adapter = VeiculoAdapter(
            veiculos = frota,
            onItemClick = { veiculoClicado ->
                Toast.makeText(context, "Iniciando rota: ${veiculoClicado.placa}", Toast.LENGTH_SHORT).show()
            },
            onDeleteClick = { veiculoParaDeletar ->
                adapter.removerVeiculo(veiculoParaDeletar)
                Toast.makeText(context, "Veículo excluído", Toast.LENGTH_SHORT).show()
            }
        )
        recyclerView.adapter = adapter

        // Mostra o formulário ao clicar no +
        fabAdicionar.setOnClickListener {
            mostrarDialogoAdicionar()
        }
    }

    private fun mostrarDialogoAdicionar() {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_adicionar_veiculo, null)
        val editModelo = dialogView.findViewById<EditText>(R.id.editModelo)
        val editMarca = dialogView.findViewById<EditText>(R.id.editMarca)
        val editAno = dialogView.findViewById<EditText>(R.id.editAno)
        val editPlaca = dialogView.findViewById<EditText>(R.id.editPlaca)

        AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Salvar") { _, _ ->
                val modelo = editModelo.text.toString()
                val marca = editMarca.text.toString()
                val ano = editAno.text.toString().toIntOrNull() ?: 2024
                val placa = editPlaca.text.toString()

                if (modelo.isNotEmpty() && placa.isNotEmpty()) {
                    val novoCarro = Veiculo(frota.size + 1, modelo, marca, ano, placa.uppercase())
                    adapter.adicionarVeiculo(novoCarro)
                } else {
                    Toast.makeText(context, "Preencha modelo e placa!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}