package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fatec_crud_app.adapter.PedidoAdapter
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class ListarPedidosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listar_pedidos)
        supportActionBar?.title = "Pedidos"

        val recycler = findViewById<RecyclerView>(R.id.recyclerPedidos)
        recycler.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            try {
                val lista = RetrofitClient.api.listarPedidos()
                recycler.adapter = PedidoAdapter(lista)
            } catch (e: retrofit2.HttpException) {
                val body = e.response()?.errorBody()?.string() ?: "sem detalhes"
                mostrarErro("HTTP ${e.code()}", body)
            } catch (e: Exception) {
                mostrarErro("Erro de rede", e.message ?: "desconhecido")
            }
        }
    }

    private fun mostrarErro(titulo: String, mensagem: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensagem)
            .setPositiveButton("OK", null)
            .show()
    }
}