package com.example.consultrapidapp1.Activity

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultrapidapp1.databinding.ActivityAppointmentBinding
import com.google.firebase.database.*
import com.razorpay.Checkout
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class AppointmentActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAppointmentBinding
    private lateinit var database: DatabaseReference
    private var doctorPhone: String = ""
    private var doctorName: String = ""
    private var patientName: String = ""
    private var patientPhone: String = ""
    private var doctorFee: String = "0" // Default fee as a string
    private var selectedDate: String = ""
    private var selectedTime: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppointmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Firebase reference
        database = FirebaseDatabase.getInstance().getReference("Appointments")

        // Get doctor and patient details from intent
        doctorPhone = intent.getStringExtra("doctorPhone") ?: ""
        doctorName = intent.getStringExtra("doctorName") ?: ""
        patientName = intent.getStringExtra("patientName") ?: ""
        patientPhone = intent.getStringExtra("patientPhone") ?: ""

        // Fetch the doctor's fee from Firebase
        fetchDoctorFee()

        binding.selectDateBtn.setOnClickListener { pickDate() }
        binding.selectTimeBtn.setOnClickListener { pickTime() }
        binding.confirmBtn.setOnClickListener { initiatePayment() }
    }

    private fun fetchDoctorFee() {
        val doctorRef = FirebaseDatabase.getInstance().getReference("Doctors").child(doctorPhone)
        doctorRef.child("doctorFee").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    doctorFee = snapshot.value.toString() // Fetch doctor fee from Firebase
                    binding.feeTxt.text = "Fee: ₹$doctorFee" // Update UI with correct fee
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@AppointmentActivity, "Failed to fetch doctor fee", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun pickDate() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(this, { _, year, month, dayOfMonth ->
            val selectedCal = Calendar.getInstance()
            selectedCal.set(year, month, dayOfMonth)

            // Check if the selected date is within the next 7 days
            val maxDate = Calendar.getInstance()
            maxDate.add(Calendar.DAY_OF_YEAR, 7)
            if (selectedCal.after(maxDate)) {
                Toast.makeText(this, "Select a date within a week", Toast.LENGTH_SHORT).show()
                return@DatePickerDialog
            }

            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            selectedDate = sdf.format(selectedCal.time)
            binding.dateTxt.text = selectedDate
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))

        datePicker.datePicker.minDate = calendar.timeInMillis // Restrict past dates
        datePicker.show()
    }

    private fun pickTime() {
        val calendar = Calendar.getInstance()
        val timePicker = TimePickerDialog(this, { _, hourOfDay, minute ->
            selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute)
            binding.timeTxt.text = selectedTime
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), false)

        timePicker.show()
    }

    private fun initiatePayment() {
        if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
            Toast.makeText(this, "Select date and time", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = doctorFee.toIntOrNull() ?: 0
        if (amount <= 0) {
            Toast.makeText(this, "Invalid doctor fee", Toast.LENGTH_SHORT).show()
            return
        }

        val checkout = Checkout()
        checkout.setKeyID("rzp_test_18iS1PyPcRVDY4") // Razorpay Test Key

        val paymentData = JSONObject()
        try {
            paymentData.put("name", doctorName)
            paymentData.put("description", "Doctor Appointment Fee")
            paymentData.put("currency", "INR")
            paymentData.put("amount", amount * 100) // Razorpay accepts amount in paise
            paymentData.put("prefill", JSONObject().put("email", "test@example.com").put("contact", patientPhone))

            checkout.open(this, paymentData)
        } catch (e: Exception) {
            Toast.makeText(this, "Error in payment: " + e.message, Toast.LENGTH_LONG).show()
        }
    }

    fun onPaymentSuccess(transactionID: String) {
        saveAppointment(transactionID)
    }

    fun onPaymentError(errorCode: Int, errorMessage: String) {
        Toast.makeText(this, "Payment Failed: $errorMessage", Toast.LENGTH_LONG).show()
    }

    private fun saveAppointment(transactionID: String) {
        val appointmentId = database.push().key!!
        val appointment = mapOf(
            "appointmentId" to appointmentId,
            "doctorPhone" to doctorPhone,
            "doctorName" to doctorName,
            "doctorFee" to doctorFee, // Save correct doctor fee
            "patientName" to patientName,
            "patientPhone" to patientPhone,
            "date" to selectedDate,
            "time" to selectedTime,
            "transactionID" to transactionID // Save transaction ID
        )

        database.child(appointmentId).setValue(appointment).addOnSuccessListener {
            Toast.makeText(this, "Appointment Confirmed!", Toast.LENGTH_SHORT).show()
            finish()
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to save appointment", Toast.LENGTH_SHORT).show()
        }
    }
}
