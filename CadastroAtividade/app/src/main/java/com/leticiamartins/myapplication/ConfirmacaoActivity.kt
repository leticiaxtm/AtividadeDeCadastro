package com.leticiamartins.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.leticiamartins.myapplication.databinding.ActivityConfirmacaoBinding

class ConfirmacaoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConfirmacaoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfirmacaoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nome = intent.getStringExtra("NOME") ?: ""
        val email = intent.getStringExtra("EMAIL") ?: ""
        val idade = intent.getStringExtra("IDADE") ?: ""
        val curso = intent.getStringExtra("CURSO") ?: ""
        val endereco = intent.getStringExtra("ENDERECO") ?: ""

        binding.tvNome.text = nome
        binding.tvEmail.text = email
        binding.tvIdade.text = idade
        binding.tvCurso.text = curso
        binding.tvEndereco.text = endereco

        binding.btnConfirmar.setOnClickListener {
            startActivity(Intent(this, SucessoActivity::class.java))
            finish()
        }

        binding.btnVoltar.setOnClickListener {
            finish()
        }
    }
}
