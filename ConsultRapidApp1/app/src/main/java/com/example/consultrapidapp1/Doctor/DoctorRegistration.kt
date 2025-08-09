package com.example.consultrapidapp1.Doctor

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.consultrapidapp1.Activity.MainActivity
import com.example.consultrapidapp1.Activity.SplashActivity
import com.example.consultrapidapp1.Authentication.LoginActivity
import com.example.consultrapidapp1.Authentication.RegistrationActivity
import com.example.consultrapidapp1.R
import com.example.consultrapidapp1.com.example.consultrapidapp1.Doctor.Doctor
import com.example.consultrapidapp1.databinding.ActivityDoctorRegistrationBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class DoctorRegistration : AppCompatActivity() {
    private lateinit var binding: ActivityDoctorRegistrationBinding
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDoctorRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.arrowDoctorRegistration.setOnClickListener{
            startActivity(Intent(this@DoctorRegistration, SplashActivity::class.java))
        }

        database = FirebaseDatabase.getInstance().getReference("Doctors")

        binding.doctorRegisterButton.setOnClickListener{
            var doctorFirstName = binding.doctorFirstName.text.toString().trim()
            var doctorLastName = binding.doctorLastName.text.toString().trim()
            var doctorPhone = binding.doctorPhone.text.toString().trim()
            var doctorDegree = binding.doctorDegree.text.toString().trim()
            var doctorSpecialization = binding.doctorSpecialization.text.toString().trim()
            var doctorExperience = binding.doctorExperience.text.toString().trim()
            var doctorRegisterPassword = binding.doctorRegisterPassword.text.toString().trim()
            var doctorConfirmPassword = binding.doctorConfirmPassword.text.toString().trim()
            var doctorFee = binding.doctorFee.text.toString().trim()
            var bioTxt = binding.bioTxt.text.toString().trim()

            if (doctorFirstName.isBlank() || doctorLastName.isBlank() || doctorPhone.isBlank() ||
                doctorDegree.isBlank() || doctorSpecialization.isBlank() || doctorExperience.isBlank() ||
                doctorRegisterPassword.isBlank() || doctorConfirmPassword.isBlank() || doctorFee.isBlank() || bioTxt.isBlank()){
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (doctorRegisterPassword!=doctorConfirmPassword){
                Toast.makeText(this, "Password and Confirm Password doesn't match!", Toast.LENGTH_LONG).show()
            }

            saveDoctor(doctorFirstName, doctorLastName, doctorPhone, doctorDegree, doctorSpecialization, doctorExperience,
                doctorRegisterPassword, doctorFee, bioTxt)
        }

        val loginPage = findViewById<TextView>(R.id.moveToDoctorLogin)
        loginPage.setOnClickListener {
            val intent = Intent(this, DoctorLogin::class.java)
            startActivity(intent)
            finish() //to remove activity from activity stack.
        }
    }
    private fun saveDoctor(doctorFirstName:String, doctorLastName:String, doctorPhone:String, doctorDegree:String,
                           doctorSpecialization:String, doctorExperience:String, doctorRegisterPassword:String,
                            doctorFee: String, bioTxt: String){
        val doctor = Doctor(doctorFirstName, doctorLastName, doctorPhone, doctorDegree, doctorSpecialization,
            doctorExperience, doctorRegisterPassword, doctorFee, bioTxt)

        database.child(doctorPhone).setValue(doctor).addOnCompleteListener{
            if (it.isSuccessful){
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@DoctorRegistration, DoctorDashboard::class.java))
            } else{
                Log.e("FirebaseError", it.exception?.message?: "Unknown Error")
                Toast.makeText(this,"Registration Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}