package com.example.fatec_crud_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
class ClientesMenuActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clientes_menu)
        supportActionBar?.title = "Clientes"

        findViewById<Button>(R.id.btnListar).setOnClickListener {
            startActivity(Intent(this, ListarClientesActivity::class.java))
        }
        findViewById<Button>(R.id.btnCadastrar).setOnClickListener {
            startActivity(Intent(this, CadastrarClienteActivity::class.java))
        }
        findViewById<Button>(R.id.btnAtualizar).setOnClickListener {
            startActivity(Intent(this, AtualizarClienteActivity::class.java))
        }
        findViewById<Button>(R.id.btnDeletar).setOnClickListener {
            startActivity(Intent(this, DeletarClienteActivity::class.java))
        }
    }
}