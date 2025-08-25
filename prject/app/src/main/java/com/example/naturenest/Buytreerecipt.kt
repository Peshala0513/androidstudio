package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityBuytreereciptBinding
import com.example.naturenest.databinding.ActivityStockviewsBinding

class Buytreerecipt : AppCompatActivity() {

    private lateinit var binding: ActivityBuytreereciptBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBuytreereciptBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buynowtreebtn.setOnClickListener {
            val intent = Intent(this, TreeMarket::class.java)
            startActivity(intent)
            finish()
        }
    }
}