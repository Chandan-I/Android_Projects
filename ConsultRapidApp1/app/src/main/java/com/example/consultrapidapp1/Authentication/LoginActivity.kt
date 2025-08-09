package com.example.consultrapidapp1.Authentication

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.R
import com.example.consultrapidapp1.Activity.MainActivity
import com.example.consultrapidapp1.Activity.SplashActivity
import com.example.consultrapidapp1.Authentication.RegistrationActivity
import com.google.firebase.database.*

class LoginActivity : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sharedPreferences = getSharedPreferences("PatientPrefs", Context.MODE_PRIVATE)

        findViewById<ImageView>(R.id.loginArrow).setOnClickListener {
            startActivity(Intent(this@LoginActivity, SplashActivity::class.java))
        }

        val signupPage = findViewById<LinearLayout>(R.id.signup)
        signupPage.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
            finish()
        }

        val phoneEditText = findViewById<EditText>(R.id.loginPhone)
        val passEditText = findViewById<EditText>(R.id.loginPassword)
        val loginButton = findViewById<Button>(R.id.loginButton)

        database = FirebaseDatabase.getInstance("https://consultrapid1-default-rtdb.firebaseio.com/")
            .getReference("Patients")

        loginButton.setOnClickListener {
            val phone = phoneEditText.text.toString().trim()
            val password = passEditText.text.toString().trim()

            if (phone.isEmpty()) {
                Toast.makeText(this, "Enter Phone Number!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                Toast.makeText(this, "Enter Password!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            validateUser(phone, password)
        }
    }

    private fun validateUser(phone: String, password: String) {
        database.child(phone).get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val storedPassword = snapshot.child("password").value.toString()
                if (storedPassword == password) {
                    val firstName = snapshot.child("firstName").value.toString()
                    val lastName = snapshot.child("lastName").value.toString()
                    val fullName = "$firstName $lastName"

                    saveToSharedPreferences(fullName, phone)

                    Toast.makeText(this, "You are Logged in!", Toast.LENGTH_LONG).show()
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Incorrect Password!", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this, "User does not exist!", Toast.LENGTH_LONG).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to connect to database!", Toast.LENGTH_LONG).show()
        }
    }

    private fun saveToSharedPreferences(name: String, phone: String) {
        val editor = sharedPreferences.edit()
        editor.putString("patientName", name)
        editor.putString("patientPhone", phone)
        editor.apply()
    }
}
