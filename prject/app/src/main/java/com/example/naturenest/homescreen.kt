package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityHomescreenBinding
import com.example.naturenest.databinding.ActivityUserAccountBinding

class homescreen : AppCompatActivity() {

    private lateinit var binding: ActivityHomescreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityHomescreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.profileImg.setOnClickListener {
            val intent = Intent(this, UserAccount::class.java)
            startActivity(intent)
            finish()
        }

        binding.reminder1.setOnClickListener {
            val intent = Intent(this, Reminders::class.java)
            startActivity(intent)
            finish()
        }

        binding.treemarketbtn.setOnClickListener {
            val intent = Intent(this, TreeMarket::class.java)
            startActivity(intent)
            finish()
        }

        binding.treeprductmarketbtn.setOnClickListener {
            val intent = Intent(this, Productmarket::class.java)
            startActivity(intent)
            finish()
        }

    }
}