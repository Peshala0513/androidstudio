package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.data_class.User
import com.example.naturenest.databinding.ActivityRegisterscreenBinding
import com.example.naturenest.databinding.ActivitySelectscreenBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class registerscreen : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterscreenBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var databaseRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegisterscreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        databaseRef = FirebaseDatabase.getInstance().reference

        binding.regLoginBtn.setOnClickListener {
            val name = binding.regUsername.text.toString()
            val email = binding.regEmail.text.toString()
            val password = binding.regPw.text.toString()
            val confirmpassword = binding.regRePw.text.toString()
            val phone = binding.regPhone.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty() && password.isNotEmpty() && confirmpassword.isNotEmpty()) {
                signUpUser(name, email, password, confirmpassword, phone)
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        binding.navLogBtn.setOnClickListener {
            val intent = Intent(this, loginScreen::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun signUpUser(
        name: String,
        email: String,
        password: String,
        confirmpassword: String,
        phone: String
    ) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val uid = firebaseAuth.currentUser?.uid
                    if (uid != null) {
                        addUserToDatabase(name, email, uid, password, phone)
                    }
                    Toast.makeText(this, "SignUp Success", Toast.LENGTH_SHORT).show()
                    directToHomescreen()
                } else {
                    Toast.makeText(
                        this,
                        "Signup Failed: ${task.exception?.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
    }

    private fun addUserToDatabase(
        name: String,
        email: String,
        uid: String,
        password: String,
        phone: String
    ) {
        val user = User(name, email, uid, password, phone)
        databaseRef.child("Users").child(uid).setValue(user)
    }

    private fun directToHomescreen() {
        val intent = Intent(this, homescreen::class.java)
        startActivity(intent)
        finish()
    }
}