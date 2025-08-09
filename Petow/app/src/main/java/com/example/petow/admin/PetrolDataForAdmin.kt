package com.example.petow.admin

class PetrolDataForAdmin (var name:String,var orderId:String,var userId: String = "",
                          var vehicleType:String,var vehicleNumber:String,
                          var fuelType:String,var liter:Int,
                          var dateTime:String,var latitude:Double,
                          var longitude:Double,var locationName:String,
                          var paymentId:String?,var totalAmount:Double)