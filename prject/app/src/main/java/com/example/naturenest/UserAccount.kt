package com.example.naturenest

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.data_class.User
import com.example.naturenest.databinding.ActivityRegisterscreenBinding
import com.example.naturenest.databinding.ActivityUserAccountBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class UserAccount : AppCompatActivity() {

    private lateinit var binding: ActivityUserAccountBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var databaseRef: DatabaseReference


    lateinit var sharedPreferences: SharedPreferences

    lateinit var gname: TextView
    lateinit var gphone: TextView
    lateinit var gemail: TextView

    private lateinit var userlist: ArrayList<User>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUserAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Firebase Auth and Database Reference
        firebaseAuth = FirebaseAuth.getInstance()
        databaseRef = FirebaseDatabase.getInstance().getReference()

        // Initialize sharedPreferences
        sharedPreferences = this.getSharedPreferences("UserSession", Context.MODE_PRIVATE)

        gname = binding.edtusersname
        gphone = binding.edtphoneNo
        gemail = binding.edtEmail


        binding.homeToBck.setOnClickListener {
            val intent = Intent(this, homescreen::class.java)
            startActivity(intent)
            finish()
        }

        binding.edtProf.setOnClickListener {
            val intent = Intent(this, EditUserAccount::class.java)
            startActivity(intent)
            finish()
        }

        binding.dltProf.setOnClickListener {
            val intent = Intent(this, DeleteUserAccount::class.java)
            startActivity(intent)
            finish()
        }

        binding.logoutbtn.setOnClickListener {
            logout()
        }

        userlist = ArrayList()

        val uid = firebaseAuth.currentUser?.uid.toString()
        listenForProfileChanges(uid)


    }

    private fun listenForProfileChanges(uid: String) {
        databaseRef.child("Users").child(uid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {

                    // Retrieve user data from snapshot
                    val name = snapshot.getValue(User::class.java)
                    val email = snapshot.getValue(User::class.java)
                    val phone = snapshot.getValue(User::class.java)

                    val user = snapshot.getValue(User::class.java)

                    println(name?.name)
                    println(email?.email)

                    // Set the values to TextViews

                    if (user != null) {
                        gname.text = name?.name
                        gemail.text = email?.email
                        gphone.text = phone?.phone
                    } else {
                        Toast.makeText(this@UserAccount, "User data not found", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    /* Toast.makeText(
                         this@Myprofile,
                         "Failed to retrieve data: ${error.message}",
                         Toast.LENGTH_SHORT
                     ).show()*/
                }
            })
    }

    private fun logout() {
        // Clear the SharedPreferences (or user session data)
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()

        // Redirect to SignIn activity
        val intent = Intent(this, loginScreen::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }


}