package com.leticiamartins.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.leticiamartins.myapplication.databinding.ActivitySucessoBinding

class SucessoActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySucessoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySucessoBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
