package com.example.petow.admin

class RepairDataForAdmin (var name:String,var orderId:String,var userId: String = "",
                          var repairType:String,var vehicleNumber:String,
                          var problem:String,
                          var dateTime:String,var latitude:Double,
                          var longitude:Double,var locationName:String,
                          var paymentId:String?,var totalAmount:Double)
