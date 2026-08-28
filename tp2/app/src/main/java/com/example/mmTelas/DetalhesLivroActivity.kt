package com.example.mmTelas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesLivroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_livro)

        val txtExibirL = findViewById<TextView>(R.id.txtExibirLivro)
        val txtExibirA = findViewById<TextView>(R.id.txtExibirAutor)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarInicio)

        val tituloO = intent.getStringExtra("dado_titulo") ?: ""
        val autorO = intent.getStringExtra("dado_autor") ?: ""

        txtExibirL.text = "Título: $tituloO"
        txtExibirA.text = "Escrito por: $autorO"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
