package com.example.mmTelas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editLivro = findViewById<EditText>(R.id.editLivro)
        val editAutor = findViewById<EditText>(R.id.editAutor)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val livro = editLivro.text.toString()
            val autor = editAutor.text.toString()

            val irParaDetalhes = Intent(this, DetalhesLivroActivity::class.java)
            irParaDetalhes.putExtra("dado_titulo", livro)
            irParaDetalhes.putExtra("dado_autor", autor)
            startActivity(irParaDetalhes)
        }
    }
}
