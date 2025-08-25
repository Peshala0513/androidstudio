package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivitySplashscreenBinding
import com.example.naturenest.databinding.ActivityStockviewsBinding

class Stockviews : AppCompatActivity() {

    private lateinit var binding: ActivityStockviewsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_stockviews)

        binding = ActivityStockviewsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buynowbtn.setOnClickListener {
            val intent = Intent(this, Buytreerecipt::class.java)
            startActivity(intent)
            finish()
        }

    }
}