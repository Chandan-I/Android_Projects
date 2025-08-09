package com.example.petow.repair

data class RepairDataOrderID (var orderId:String,var repairType:String,
                              var vehicleNumber:String,var problem:String,
                              var dateTime:String,var latitude:Double,
                              var longitude:Double,var locationName:String,
                              var paymentId:String?,var totalAmount:Double)
