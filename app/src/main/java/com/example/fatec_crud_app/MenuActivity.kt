package com.example.fatec_crud_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        findViewById<Button>(R.id.btnClientes).setOnClickListener {
            startActivity(Intent(this, ClientesMenuActivity::class.java))
        }

        findViewById<Button>(R.id.btnPedidos).setOnClickListener {
            startActivity(Intent(this, PedidosMenuActivity::class.java))
        }
    }
}