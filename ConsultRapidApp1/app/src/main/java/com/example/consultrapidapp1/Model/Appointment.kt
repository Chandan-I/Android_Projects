package com.example.consultrapidapp1.Doctor

data class Appointment(
    val appointmentId: String = "",
    val doctorPhone: String = "",
    val doctorName: String = "",
    val doctorFee: String = "",
    val patientName: String = "",
    val patientPhone: String = "",
    val date: String = "",
    val time: String = "",
    val transactionID: String = ""
)
