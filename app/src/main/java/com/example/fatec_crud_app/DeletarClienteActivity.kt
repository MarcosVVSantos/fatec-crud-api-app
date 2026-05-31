package com.example.fatec_crud_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import com.example.fatec_crud_app.network.RetrofitClient
import kotlinx.coroutines.launch

class DeletarClienteActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deletar_cliente)
        supportActionBar?.title = "Deletar Cliente"

        val etId = findViewById<EditText>(R.id.etId)

        findViewById<Button>(R.id.btnDeletar).setOnClickListener {
            val idText = etId.text.toString().trim()

            if (idText.isEmpty()) {
                Toast.makeText(this, "Informe o ID do cliente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = idText.toIntOrNull() ?: run {
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Confirmar exclusão")
                .setMessage("Deseja deletar o cliente #$id?")
                .setPositiveButton("Deletar") { _, _ ->
                    lifecycleScope.launch {
                        try {
                            RetrofitClient.api.deletarCliente(id)
                            Toast.makeText(this@DeletarClienteActivity, "Cliente deletado!", Toast.LENGTH_SHORT).show()
                            etId.text.clear()
                        } catch (e: Exception) {
                            Toast.makeText(this@DeletarClienteActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}