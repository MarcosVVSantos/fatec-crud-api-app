package com.example.fatec_crud_app.model

data class Pedido(
    val id: Int?,
    val cliente_id: Int,
    val descricao: String,
    val valor: Double,
    val cliente_nome: String?
)