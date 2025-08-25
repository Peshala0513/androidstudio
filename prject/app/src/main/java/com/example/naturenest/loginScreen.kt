package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.databinding.ActivityLoginScreenBinding
import com.example.naturenest.databinding.ActivityRegisterscreenBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class loginScreen : AppCompatActivity() {

    private lateinit var binding: ActivityLoginScreenBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var databaseRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        databaseRef = FirebaseDatabase.getInstance().reference

        directToRegister( )

        binding.logLoginBtn.setOnClickListener {
            val email = binding.logEmail.text.toString()
            val password = binding.logPw.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                loginUser(email, password)
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }

    }

    private fun loginUser(email: String, password: String) {

            // Proceed with normal user login
            firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        val uid = firebaseAuth.currentUser?.uid
                        if (uid != null) {
                            fetchUserData(uid)
                        }
                        Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                        loginToHome()
                    } else {
                        Toast.makeText(
                            this,
                            "Login Failed: ${task.exception?.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }

    private fun fetchUserData(uid: String) {
        databaseRef.child("Users").child(uid).get().addOnSuccessListener {
            if (it.exists()) {
                //val email = it.child("email").value
                val name = it.child("name").value
                // val password = it.child("password").value

                Toast.makeText(this, "Welcome,$name!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "User data not found", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to retrieve user data", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loginToHome() {
        val intent = Intent(this, splashscreen::class.java)
        startActivity(intent)
        finish()
    }

    // Navigate to Register screen
    private fun directToRegister() {
        val intent = Intent(this, registerscreen::class.java)
        startActivity(intent)
        finish()
    }
}
