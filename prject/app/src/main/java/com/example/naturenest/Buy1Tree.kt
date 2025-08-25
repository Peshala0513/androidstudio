package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityBuy1TreeBinding
import com.example.naturenest.databinding.ActivityTreeMarketBinding

class Buy1Tree : AppCompatActivity() {

    private lateinit var binding: ActivityBuy1TreeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBuy1TreeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.treemarkethome.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }

        binding.buytrees.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }


    }
}