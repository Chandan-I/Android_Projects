package com.example.consultrapidapp1.Doctor

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultrapidapp1.databinding.ActivityDoctorAppointmentsBinding
import com.google.firebase.database.*

class DoctorAppointments : AppCompatActivity() {

    private lateinit var binding: ActivityDoctorAppointmentsBinding
    private lateinit var database: DatabaseReference
    private lateinit var appointmentList: MutableList<Appointment>
    private lateinit var adapter: AppointmentAdapter
    private var doctorPhone: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDoctorAppointmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Firebase Database
        database = FirebaseDatabase.getInstance().getReference("Appointments")

        // Retrieve doctor's phone number from SharedPreferences
        val sharedPref = getSharedPreferences("DoctorPrefs", Context.MODE_PRIVATE)
        doctorPhone = sharedPref.getString("doctorPhone", null)

        // Initialize RecyclerView
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        appointmentList = mutableListOf()
        adapter = AppointmentAdapter(appointmentList)
        binding.recyclerView.adapter = adapter

        if (doctorPhone != null) {
            fetchAppointments()
        } else {
            showToast("Doctor details not found!")
        }
    }

    private fun fetchAppointments() {
        database.orderByChild("doctorPhone").equalTo(doctorPhone)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    appointmentList.clear()
                    if (snapshot.exists()) {
                        for (appointmentSnapshot in snapshot.children) {
                            val appointment = appointmentSnapshot.getValue(Appointment::class.java)
                            if (appointment != null) {
                                appointmentList.add(appointment)
                            }
                        }
                        adapter.notifyDataSetChanged()
                    } else {
                        showToast("No Appointments Found!")
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    showToast("Failed to fetch appointments: ${error.message}")
                }
            })
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
