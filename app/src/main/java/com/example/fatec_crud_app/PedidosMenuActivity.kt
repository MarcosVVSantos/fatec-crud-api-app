package com.example.fatec_crud_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
class PedidosMenuActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedidos_menu)
        supportActionBar?.title = "Pedidos"

        findViewById<Button>(R.id.btnListar).setOnClickListener {
            startActivity(Intent(this, ListarPedidosActivity::class.java))
        }
        findViewById<Button>(R.id.btnCadastrar).setOnClickListener {
            startActivity(Intent(this, CadastrarPedidoActivity::class.java))
        }
        findViewById<Button>(R.id.btnAtualizar).setOnClickListener {
            startActivity(Intent(this, AtualizarPedidoActivity::class.java))
        }
        findViewById<Button>(R.id.btnDeletar).setOnClickListener {
            startActivity(Intent(this, DeletarPedidoActivity::class.java))
        }
    }
}