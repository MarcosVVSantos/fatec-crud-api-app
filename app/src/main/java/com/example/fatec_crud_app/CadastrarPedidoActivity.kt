package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.example.fatec_crud_app.model.Pedido
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class CadastrarPedidoActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastrar_pedido)
        supportActionBar?.title = "Cadastrar Pedido"

        val etClienteId = findViewById<EditText>(R.id.etClienteId)
        val etDescricao = findViewById<EditText>(R.id.etDescricao)
        val etValor = findViewById<EditText>(R.id.etValor)

        findViewById<Button>(R.id.btnSalvar).setOnClickListener {
            val clienteIdText = etClienteId.text.toString().trim()
            val descricao = etDescricao.text.toString().trim()
            val valorText = etValor.text.toString().trim()

            if (clienteIdText.isEmpty() || descricao.isEmpty() || valorText.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val clienteId = clienteIdText.toIntOrNull() ?: run {
                Toast.makeText(this, "ID do cliente inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val valor = valorText.replace(",", ".").toDoubleOrNull() ?: run {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    RetrofitClient.api.criarPedido(Pedido(null, clienteId, descricao, valor, null))
                    Toast.makeText(this@CadastrarPedidoActivity, "Pedido cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
                    etClienteId.text.clear()
                    etDescricao.text.clear()
                    etValor.text.clear()
                } catch (e: Exception) {
                    Toast.makeText(this@CadastrarPedidoActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}