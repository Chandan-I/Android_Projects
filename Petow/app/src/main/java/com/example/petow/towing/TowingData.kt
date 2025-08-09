package com.example.petow.towing

data class TowingData(
    var vehicleType: String,
    var vehicleNumber: String,
    var pickLocation: String,
    var dateTime: String,
    var latitude: Double,
    var longitude: Double,
    var paymentId: String?,
    var totalAmount: Double
)
