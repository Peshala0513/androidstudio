package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityIndividualProductBinding
import com.example.naturenest.databinding.ActivityProductmarketBinding

class IndividualProduct : AppCompatActivity() {

    private lateinit var binding: ActivityIndividualProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityIndividualProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.individualbckhome.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }


    }
}