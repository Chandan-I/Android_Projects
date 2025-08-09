package com.example.consultrapidapp1.Doctor

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.databinding.ActivityDoctorDashboardBinding
import com.google.firebase.database.*

class DoctorDashboard : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private lateinit var helloDoctorText: TextView
    private lateinit var doctorFirstName: TextView
    private lateinit var doctorLastName: TextView
    private lateinit var doctorPhone: TextView
    private lateinit var doctorDegree: TextView
    private lateinit var doctorSpecialization: TextView
    private lateinit var doctorExperience: TextView
    private lateinit var doctorFee: TextView
    private lateinit var doctorBio: TextView
    private lateinit var editProfileButton: Button
    private lateinit var viewAppointmentsButton: Button
    private lateinit var binding: ActivityDoctorDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDoctorDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = FirebaseDatabase.getInstance().getReference("Doctors")

        // Retrieve stored phone number
        val sharedPref = getSharedPreferences("DoctorPrefs", Context.MODE_PRIVATE)
        val currentDoctorId = sharedPref.getString("doctorPhone", null)

        if (currentDoctorId != null) {
            fetchDoctorData(currentDoctorId)
        } else {
            showToast("Failed to get doctor details!")
        }

        // Initialize UI components
        helloDoctorText = binding.helloDoctorText
        doctorFirstName = binding.doctorFirstName
        doctorLastName = binding.doctorLastName
        doctorPhone = binding.doctorPhone
        doctorDegree = binding.doctorDegree
        doctorSpecialization = binding.doctorSpecialization
        doctorExperience = binding.doctorExperience
        doctorFee = binding.doctorFee
        doctorBio = binding.doctorBio
        editProfileButton = binding.editProfileButton
        viewAppointmentsButton = binding.viewAppointmentsButton

        // Edit Profile Button Click
        editProfileButton.setOnClickListener {
            startActivity(Intent(this, DoctorEditProfile::class.java))
        }

        // View Appointments Button Click
        viewAppointmentsButton.setOnClickListener {
            startActivity(Intent(this, DoctorAppointments::class.java))
        }
    }

    private fun fetchDoctorData(phoneNumber: String) {
        database.child(phoneNumber).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val doctor = snapshot.getValue(DoctorProfile::class.java)
                    if (doctor != null) {
                        helloDoctorText.text = "Hello Dr. ${doctor.doctorFirstName} ${doctor.doctorLastName}"
                        doctorFirstName.text = doctor.doctorFirstName
                        doctorLastName.text = doctor.doctorLastName
                        doctorPhone.text = doctor.doctorPhone
                        doctorDegree.text = doctor.doctorDegree
                        doctorSpecialization.text = doctor.doctorSpecialization
                        doctorExperience.text = "${doctor.doctorExperience} years"
                        doctorFee.text = "Fee: ₹${doctor.doctorFee}"
                        doctorBio.text = doctor.bioTxt
                    }
                } else {
                    showToast("Doctor not found!")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                showToast("Failed to load data: ${error.message}")
            }
        })
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
