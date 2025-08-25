package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityHomescreenBinding
import com.example.naturenest.databinding.ActivityProductmarketBinding

class Productmarket : AppCompatActivity() {

    private lateinit var binding: ActivityProductmarketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityProductmarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bckhome.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }

        binding.button1.setOnClickListener {
            val intent = Intent(this, IndividualProduct::class.java)
            startActivity(intent)
            finish()
        }
    }
}