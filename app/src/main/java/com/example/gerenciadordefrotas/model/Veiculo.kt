package com.example.gerenciadordefrotas.model

data class Veiculo(
    val id: Int,
    val modelo: String,
    val marca: String,
    val ano: Int,
    val placa: String // Adicionamos a placa!
)