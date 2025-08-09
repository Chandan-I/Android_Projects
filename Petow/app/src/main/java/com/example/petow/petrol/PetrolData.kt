package com.example.petow.petrol

data class PetrolData (var vehicleType:String,
                       var vehicleNumber:String,
                       var fuelType:String,
                       var liter:Int,
                       var dateTime:String,
                       var latitude:Double,
                       var longitude:Double,
                       var locationName:String,
                       var paymentId:String?,
                       var totalAmount:Double)
