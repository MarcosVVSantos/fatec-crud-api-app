package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.example.fatec_crud_app.model.Cliente
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class AtualizarClienteActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_atualizar_cliente)
        supportActionBar?.title = "Atualizar Cliente"

        val etId = findViewById<EditText>(R.id.etId)
        val etNome = findViewById<EditText>(R.id.etNome)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        findViewById<Button>(R.id.btnAtualizar).setOnClickListener {
            val idText = etId.text.toString().trim()
            val nome = etNome.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (idText.isEmpty() || nome.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = idText.toIntOrNull() ?: run {
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    RetrofitClient.api.atualizarCliente(id, Cliente(id, nome, email))
                    Toast.makeText(this@AtualizarClienteActivity, "Cliente atualizado!", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@AtualizarClienteActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}