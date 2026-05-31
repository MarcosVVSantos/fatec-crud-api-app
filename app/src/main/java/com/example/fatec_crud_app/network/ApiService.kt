package com.example.fatec_crud_app.network

import com.example.fatec_crud_app.model.Cliente
import com.example.fatec_crud_app.model.Pedido
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ── Clientes ────────────────────────────────────────────────────────────────

    @GET("clientes")
    suspend fun listarClientes(): List<Cliente>

    @POST("clientes")
    suspend fun criarCliente(@Body cliente: Cliente): Cliente

    @PUT("clientes/{id}")
    suspend fun atualizarCliente(@Path("id") id: Int, @Body cliente: Cliente): Cliente

    @DELETE("clientes/{id}")
    suspend fun deletarCliente(@Path("id") id: Int): Response<Unit>

    // ── Pedidos ──────────────────────────────────────────────────────────────────

    @GET("pedidos")
    suspend fun listarPedidos(): List<Pedido>

    @POST("pedidos")
    suspend fun criarPedido(@Body pedido: Pedido): Pedido

    @PUT("pedidos/{id}")
    suspend fun atualizarPedido(@Path("id") id: Int, @Body pedido: Pedido): Pedido

    @DELETE("pedidos/{id}")
    suspend fun deletarPedido(@Path("id") id: Int): Response<Unit>
}