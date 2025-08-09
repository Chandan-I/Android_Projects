package com.example.consultrapidapp1.Authentication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.Activity.MainActivity
import com.example.consultrapidapp1.Activity.SplashActivity
import com.example.consultrapidapp1.R
import com.example.consultrapidapp1.User
import com.example.consultrapidapp1.databinding.ActivityRegistrationBinding
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding : ActivityRegistrationBinding
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.arrowId.setOnClickListener{
            startActivity(Intent(this@RegistrationActivity, SplashActivity::class.java))
        }

        database = FirebaseDatabase.getInstance().getReference("Patients")


        binding.registerButton.setOnClickListener{
            val phone = binding.phone.text.toString().trim()
            val password = binding.registerPassword.text.toString().trim()
            val confirmPassword = binding.confirmPassword.text.toString().trim()
            val firstName = binding.firstName.text.toString().trim()
            val lastName = binding.lastName.text.toString().trim()
           /* val phone = binding.phone.text.toString().trim() */

            if (phone.isBlank() || password.isBlank() || confirmPassword.isBlank() || firstName.isBlank() || lastName.isBlank()){
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password!=confirmPassword){
                Toast.makeText(this, "Password and Confirm Password doesn't match!", Toast.LENGTH_LONG).show()
            }

            saveUser(firstName, lastName, phone, password)
        }
        val loginPage = findViewById<TextView>(R.id.moveToLoginButton)
        loginPage.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() //to remove activity from activity stack.
        }
    }
    private fun saveUser(firstName: String, lastName: String, phone: String, password: String) {

//        val userId = database.push().key?: return
        val user = User(firstName, lastName, phone, password)

        database.child(phone).setValue(user).addOnCompleteListener{
            if (it.isSuccessful){
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@RegistrationActivity, MainActivity::class.java))
            } else{
                Log.e("FirebaseError", it.exception?.message?: "Unknown Error")
                Toast.makeText(this,"Registration Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}


