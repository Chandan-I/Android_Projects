package com.example.consultrapidapp1.Doctor

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.Activity.SplashActivity
import com.example.consultrapidapp1.databinding.ActivityDoctorLoginBinding
import com.google.firebase.database.DatabaseReference
import com.example.consultrapidapp1.R
import com.google.firebase.database.FirebaseDatabase

class DoctorLogin : AppCompatActivity() {
    private lateinit var binding: ActivityDoctorLoginBinding
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDoctorLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        findViewById<ImageView>(R.id.doctorLoginArrow).setOnClickListener {
            startActivity(Intent(this@DoctorLogin, SplashActivity::class.java))
        }

        val signupPage = binding.moveToDoctorSignup
        signupPage.setOnClickListener {
            val intent = Intent(this, DoctorRegistration::class.java)
            startActivity(intent)
            finish()
        }

        val doctorLoginButton = binding.doctorLoginButton
        database = FirebaseDatabase.getInstance("https://consultrapid1-default-rtdb.firebaseio.com/")
            .getReference("Doctors")

        doctorLoginButton.setOnClickListener {
            val doctorLoginPhone = binding.doctorLoginPhone.text.toString().trim()
            val doctorLoginPassword = binding.doctorLoginPassword.text.toString().trim()

            if (doctorLoginPhone.isEmpty()) {
                Toast.makeText(this, "Enter Phone Number!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (doctorLoginPassword.isEmpty()) {
                Toast.makeText(this, "Enter Password!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            validateDoctor(doctorLoginPhone, doctorLoginPassword)
        }
    }

    private fun validateDoctor(doctorLoginPhone: String, doctorLoginPassword: String) {
        database.child(doctorLoginPhone).get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val storedPassword = snapshot.child("doctorRegisterPassword").value.toString()
                if (storedPassword == doctorLoginPassword) {
                    Toast.makeText(this, "You are Logged in!", Toast.LENGTH_SHORT).show()

                    // ✅ Save doctor phone number in SharedPreferences
                    val sharedPref = getSharedPreferences("DoctorPrefs", Context.MODE_PRIVATE)
                    sharedPref.edit().putString("doctorPhone", doctorLoginPhone).apply()

                    // Navigate to Doctor Dashboard
                    val intent = Intent(this@DoctorLogin, DoctorDashboard::class.java)
                    startActivity(intent)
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
}
