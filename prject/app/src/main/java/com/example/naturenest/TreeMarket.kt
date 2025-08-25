package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityHomescreenBinding
import com.example.naturenest.databinding.ActivityTreeMarketBinding

class TreeMarket : AppCompatActivity() {

    private lateinit var binding:ActivityTreeMarketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityTreeMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.treemarkethome.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }

        binding.tm1.setOnClickListener {
            val intent = Intent(this, Buy1Tree::class.java)
            startActivity(intent)
            finish()
        }

    }
}