package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.example.fatec_crud_app.model.Cliente
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class CadastrarClienteActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastrar_cliente)
        supportActionBar?.title = "Cadastrar Cliente"

        val etNome = findViewById<EditText>(R.id.etNome)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        findViewById<Button>(R.id.btnSalvar).setOnClickListener {
            val nome = etNome.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (nome.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    RetrofitClient.api.criarCliente(Cliente(null, nome, email))
                    Toast.makeText(this@CadastrarClienteActivity, "Cliente cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
                    etNome.text.clear()
                    etEmail.text.clear()
                } catch (e: Exception) {
                    Toast.makeText(this@CadastrarClienteActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}