package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityMainBinding
import com.example.naturenest.databinding.ActivitySelectscreenBinding

class selectscreen : AppCompatActivity() {

    private lateinit var binding: ActivitySelectscreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySelectscreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.navtologinscrreen.setOnClickListener {
            navtoLoginScreen()
        }

        binding.directsignupbtn.setOnClickListener {
            navtoSignUpScreen()
        }

    }

    private fun navtoSignUpScreen() {
        val intent = Intent(this, registerscreen::class.java)
        startActivity(intent)
        finish()
    }

    private fun navtoLoginScreen() {
        val intent = Intent(this, loginScreen::class.java)
        startActivity(intent)
        finish()
    }
}