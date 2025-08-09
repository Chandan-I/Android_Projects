package com.example.petow.towing

data class TowingDataOrderID(
    val orderId: String,
    val userId: String,
    val vehicleType: String,
    val vehicleNumber: String,
    val pickLocation: String,
    val dateTime: String,
    val latitude: Double,
    val longitude: Double,
    val paymentId: String?,
    val totalAmount: Double
)
