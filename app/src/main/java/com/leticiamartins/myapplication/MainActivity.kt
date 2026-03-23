package com.leticiamartins.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.leticiamartins.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCadastrar.setOnClickListener {
            val nome = binding.etNome.text.toString()
            val email = binding.etEmail.text.toString()
            val idade = binding.etIdade.text.toString()
            val curso = binding.etCurso.text.toString()
            val endereco = binding.etEndereco.text.toString()

            if (nome.isEmpty() || email.isEmpty() || idade.isEmpty() ||
                curso.isEmpty() || endereco.isEmpty()
            ) {
                Toast.makeText(this, "Preencha todos os dados!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ConfirmacaoActivity::class.java)
            intent.putExtra("NOME", nome)
            intent.putExtra("EMAIL", email)
            intent.putExtra("IDADE", idade)
            intent.putExtra("CURSO", curso)
            intent.putExtra("ENDERECO", endereco)
            startActivity(intent)
        }
    }
}