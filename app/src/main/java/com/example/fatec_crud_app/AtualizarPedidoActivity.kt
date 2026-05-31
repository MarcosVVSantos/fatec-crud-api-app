package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.example.fatec_crud_app.model.Pedido
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class AtualizarPedidoActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_atualizar_pedido)
        supportActionBar?.title = "Atualizar Pedido"

        val etId = findViewById<EditText>(R.id.etId)
        val etDescricao = findViewById<EditText>(R.id.etDescricao)
        val etValor = findViewById<EditText>(R.id.etValor)

        findViewById<Button>(R.id.btnAtualizar).setOnClickListener {
            val idText = etId.text.toString().trim()
            val descricao = etDescricao.text.toString().trim()
            val valorText = etValor.text.toString().trim()

            if (idText.isEmpty() || descricao.isEmpty() || valorText.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = idText.toIntOrNull() ?: run {
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val valor = valorText.replace(",", ".").toDoubleOrNull() ?: run {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    // cliente_id = 0 pois a API de update só exige descricao e valor;
                    // ajuste se sua API exigir cliente_id no corpo do PUT
                    RetrofitClient.api.atualizarPedido(id, Pedido(id, 0, descricao, valor, null))
                    Toast.makeText(this@AtualizarPedidoActivity, "Pedido atualizado!", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@AtualizarPedidoActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}