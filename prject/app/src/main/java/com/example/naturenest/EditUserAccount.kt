package com.example.naturenest

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.naturenest.data_class.User
import com.example.naturenest.databinding.ActivityEditUserAccountBinding
import com.example.naturenest.databinding.ActivityUserAccountBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class EditUserAccount : AppCompatActivity() {

    private lateinit var binding: ActivityEditUserAccountBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var databaseRef: DatabaseReference

    lateinit var gname: EditText
    lateinit var gphone: EditText
    lateinit var gemail: EditText
    lateinit var getpw: EditText

    private lateinit var userlist: ArrayList<User>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityEditUserAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Firebase Auth and Database Reference
        firebaseAuth = FirebaseAuth.getInstance()
        databaseRef = FirebaseDatabase.getInstance().getReference()

        gname = binding.edtusersname
        gphone = binding.edtphoneNo
        gemail = binding.edtEmail
        getpw = binding.edtpw

        userlist = ArrayList()

        retriveUserprofile()

        binding.viewProfileBck.setOnClickListener {
            val intent = Intent(this, UserAccount::class.java)
            startActivity(intent)
            finish()
        }

        binding.edtProfileAccept.setOnClickListener {
            updateProfile()
        }

    }


    private fun retriveUserprofile() {
        val currentUser = firebaseAuth.currentUser
        currentUser?.let {
            val uid = it.uid

            // Retrieve data from Firebase Realtime Database
            databaseRef.child("Users").child(uid)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {

                        val names = snapshot.child("name").value.toString()
                        val phoneNO = snapshot.child("phone").value.toString()
                        val emails = snapshot.child("email").value.toString()
                        val pw = snapshot.child("password").value.toString()

                        // Set these values to EditText fields
                        //gname.setText(name)
                        //gphone.setText(phoneNO)
                        //gemail.setText(emails)

                        findViewById<EditText>(R.id.edtusersname).setText(names)
                        findViewById<EditText>(R.id.edtEmail).setText(emails)
                        findViewById<EditText>(R.id.edtphone_no).setText(phoneNO)
                        findViewById<EditText>(R.id.edtpw).setText(pw)

                    }

                    override fun onCancelled(error: DatabaseError) {
                        /* Toast.makeText(
                            this@Myprofile,
                            "Failed to load profile",
                            Toast.LENGTH_SHORT
                        ).show()*/
                    }
                })

        }
    }

    private fun updateProfile() {
        val newName = gname.text.toString()
        val newphone = gphone.text.toString()
        val newemail = gemail.text.toString()
        val newpw = getpw.text.toString()

        databaseRef.child("Users").child(firebaseAuth.currentUser?.uid.toString())
            .setValue(
                User(
                    newName,
                    newemail,
                    firebaseAuth.currentUser?.uid.toString(),
                    newpw,
                    newphone
                )
            )
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(
                        this@EditUserAccount,
                        "Profile updated successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                    val intent = Intent(this, UserAccount::class.java)
                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(
                        this@EditUserAccount,
                        "Failed to update profile",
                        Toast.LENGTH_SHORT
                    )
                }
            }

    }
}