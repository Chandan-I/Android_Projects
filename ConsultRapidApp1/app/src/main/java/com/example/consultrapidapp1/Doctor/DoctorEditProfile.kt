package com.example.consultrapidapp1.Doctor

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.R
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class DoctorEditProfile : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etDegree: EditText
    private lateinit var etSpecialization: EditText
    private lateinit var etExperience: EditText
    private lateinit var etFee: EditText
    private lateinit var etBio: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_edit_profile)

        database = FirebaseDatabase.getInstance().getReference("Doctors")

        // Retrieve stored phone number (used as doctor ID)
        val sharedPref = getSharedPreferences("DoctorPrefs", Context.MODE_PRIVATE)
        val doctorPhone = sharedPref.getString("doctorPhone", null)

        // Initialize UI components
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        etPhone = findViewById(R.id.etPhone)
        etDegree = findViewById(R.id.etDegree)
        etSpecialization = findViewById(R.id.etSpecialization)
        etExperience = findViewById(R.id.etExperience)
        etFee = findViewById(R.id.etFee)
        etBio = findViewById(R.id.etBio)
        btnSave = findViewById(R.id.btnSave)

        // Load existing data
        if (doctorPhone != null) {
            loadDoctorData(doctorPhone)
        }

        // Save updated details
        btnSave.setOnClickListener {
            if (doctorPhone != null) {
                updateDoctorProfile(doctorPhone)
            }
        }
    }

    private fun loadDoctorData(doctorPhone: String) {
        database.child(doctorPhone).get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                etFirstName.setText(snapshot.child("doctorFirstName").value.toString())
                etLastName.setText(snapshot.child("doctorLastName").value.toString())
                etPhone.setText(snapshot.child("doctorPhone").value.toString())
                etDegree.setText(snapshot.child("doctorDegree").value.toString())
                etSpecialization.setText(snapshot.child("doctorSpecialization").value.toString())
                etExperience.setText(snapshot.child("doctorExperience").value.toString())
                etFee.setText(snapshot.child("doctorFee").value.toString())
                etBio.setText(snapshot.child("bioTxt").value.toString())
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateDoctorProfile(doctorPhone: String) {
        val updatedDoctor = mapOf(
            "doctorFirstName" to etFirstName.text.toString(),
            "doctorLastName" to etLastName.text.toString(),
            "doctorPhone" to etPhone.text.toString(),
            "doctorDegree" to etDegree.text.toString(),
            "doctorSpecialization" to etSpecialization.text.toString(),
            "doctorExperience" to etExperience.text.toString(),
            "doctorFee" to etFee.text.toString(),
            "bioTxt" to etBio.text.toString()
        )

        database.child(doctorPhone).updateChildren(updatedDoctor).addOnSuccessListener {
            Toast.makeText(this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show()
            finish() // Close the activity after saving
        }.addOnFailureListener {
            Toast.makeText(this, "Update Failed", Toast.LENGTH_SHORT).show()
        }
    }
}
