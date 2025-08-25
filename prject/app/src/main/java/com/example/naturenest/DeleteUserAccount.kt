package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityDeleteUserAccountBinding
import com.example.naturenest.databinding.ActivityEditUserAccountBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class DeleteUserAccount : AppCompatActivity() {

    private lateinit var binding: ActivityDeleteUserAccountBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var databaseRef: DatabaseReference


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDeleteUserAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Firebase Auth and Database Reference
        firebaseAuth = FirebaseAuth.getInstance()
        databaseRef = FirebaseDatabase.getInstance().getReference()

        binding.deltToProf.setOnClickListener {
            val intent = Intent(this, UserAccount::class.java)
            startActivity(intent)
            finish()
        }

        binding.deleteAccountBtn.setOnClickListener {
            deleteAccount()
        }

    }

    private fun deleteAccount() {
        databaseRef.child("Users").child(firebaseAuth.currentUser?.uid.toString()).removeValue()
        val intent = Intent(this, registerscreen::class.java)
        startActivity(intent)
    }
}