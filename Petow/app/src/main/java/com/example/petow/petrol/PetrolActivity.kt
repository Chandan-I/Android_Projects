package com.example.petow.petrol

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Looper

import androidx.activity.result.contract.ActivityResultContracts

import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.petow.HistroyActivity
import com.example.petow.R
import com.google.android.gms.location.*
import com.google.firebase.database.FirebaseDatabase
import com.razorpay.Checkout
import com.razorpay.PaymentResultListener
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class PetrolActivity : AppCompatActivity() , PaymentResultListener{
    lateinit var vehicle:String
    lateinit var fuel:String
    var liter:Int=0
    lateinit var vehicleNumber:String
    var lati:Double=0.0
    var longi:Double=0.0
    lateinit var locationName:String
    lateinit var amountTextView:TextView
    var amount=0
    private var totalAmount:Double=0.0
    lateinit var print:TextView
    lateinit var formattedDateTime:String
    private var id:String=""
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationRequest: LocationRequest
    private lateinit var locationCallback: LocationCallback
    lateinit var editTextLocation:EditText
    private lateinit var database: FirebaseDatabase
    private lateinit var sharedPreferences: SharedPreferences
    private val locationPermissionRequest =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
            ) {
                checkLocationEnabled()
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show()
            }
        }
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_petrol)

        val spinnerVehicleType = findViewById<Spinner>(R.id.spinnerVehicleType)
        val spinnerFuelType = findViewById<Spinner>(R.id.spinnerFuelType)
        val spinnerLiters = findViewById<Spinner>(R.id.spinnerLiters)
        val editTextVehicleNumber = findViewById<EditText>(R.id.editTextVehicleNumber)
        print = findViewById<TextView>(R.id.print)
        editTextLocation = findViewById<EditText>(R.id.editGetLocation)
        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)
        val locationBtn = findViewById<Button>(R.id.getLocation)
        amountTextView = findViewById(R.id.amount)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        database = FirebaseDatabase.getInstance()
        sharedPreferences= this.getSharedPreferences("Login", Context.MODE_PRIVATE)

        val name = sharedPreferences.getString("userName","")
        id = sharedPreferences.getString("userId","")!!

        val vehicleTypes = arrayOf("Vehicle Type","Bike", "Scooter", "Car", "Truck")
        val fuelTypes = arrayOf("Fuel Type","Petrol", "Diesel")
        val literOptions = arrayOf("Liter Qty","2", "4", "6", "8","10")

        setAdapter(spinnerVehicleType, vehicleTypes)
        setAdapter(spinnerFuelType, fuelTypes)
        setAdapter(spinnerLiters, literOptions)

        locationBtn.setOnClickListener {
            locationPermissionRequest.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
        setupLocationCallback()

        buttonSubmit.setOnClickListener {

            if (validateInputs(spinnerVehicleType, spinnerFuelType, spinnerLiters,
                    editTextVehicleNumber, editTextLocation)) {
                vehicle = spinnerVehicleType.selectedItem.toString()
                fuel = spinnerFuelType.selectedItem.toString()
                liter = spinnerLiters.selectedItem.toString().toInt()
                vehicleNumber = editTextVehicleNumber.text.toString()

                val currentTimeMillis = System.currentTimeMillis()
                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                formattedDateTime = dateFormat.format(Date(currentTimeMillis))
                amount = liter * 100

                val dialogView = layoutInflater.inflate(R.layout.custom_petrol_dialog, null)
                val dialog = android.app.AlertDialog.Builder(this)
                    .setView(dialogView)
                    .setCancelable(false)
                    .create()

                val userIdTextView = dialogView.findViewById<TextView>(R.id.userIdTextView)
                val fuelTypeTextView = dialogView.findViewById<TextView>(R.id.fuelTypeTextView)
                val locationTextView = dialogView.findViewById<TextView>(R.id.locationTextView)
                val amountTextView = dialogView.findViewById<TextView>(R.id.amountTextView)
                val visitingTextView = dialogView.findViewById<TextView>(R.id.visitingTextView)
                val totalTextView = dialogView.findViewById<TextView>(R.id.totalTextView)
                val proceedToPayButton = dialogView.findViewById<Button>(R.id.proceedToPayButton)
                val cancelButton = dialogView.findViewById<Button>(R.id.cancelButton)

                val visitingAmount=50
                totalAmount= (amount+visitingAmount).toDouble()
                fuelTypeTextView.text = "$fuel ($liter L)"
                locationTextView.text = "$locationName"
                amountTextView.text = "₹$amount"
                visitingTextView.text="₹"+visitingAmount
                totalTextView.text= ""+totalAmount
                userIdTextView.text = "$id"

                proceedToPayButton.setOnClickListener {
                    Toast.makeText(this, "Proceeding to Payment...", Toast.LENGTH_SHORT).show()
                    val co = Checkout()
                    co.setKeyID("rzp_test_18iS1PyPcRVDY4")
                    try {
                        val options = JSONObject()
                        val totalInPaisa=totalAmount*100
                        options.put("name", name)
                        options.put("description", fuel)
                        options.put("currency", "INR")
                        options.put("amount", ""+totalInPaisa)
                        options.put("prefill.email", "")
                        options.put("prefill.contact", id)
                        co.open(this@PetrolActivity, options)
                    } catch (e: Exception) {
                        Toast.makeText(this, "Error: " + e.message, Toast.LENGTH_LONG).show()
                        e.printStackTrace()
                    }
                    dialog.dismiss()
                }

                cancelButton.setOnClickListener {
                    dialog.dismiss()
                }
                dialog.show()
            }
        }
    }


    private fun setAdapter(spinner: Spinner, items: Array<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun checkLocationEnabled() {
        val locationManager = getSystemService(LOCATION_SERVICE) as LocationManager
        if (!locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) &&
            !locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
        ) {
            Toast.makeText(this, "Please enable location services", Toast.LENGTH_SHORT).show()
        } else {
            getCurrentLocation()
        }
    }
    private fun setupLocationCallback() {
        locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            5000
        ).apply {
            setMinUpdateIntervalMillis(2000) // Minimum update interval
            setWaitForAccurateLocation(false) // Avoid waiting for perfect accuracy
        }.build()
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                for (location in locationResult.locations) {
                    updateLocationUI(location)
                }
                fusedLocationClient.removeLocationUpdates(locationCallback)
            }
        }
    }
    private fun getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show()
            return
        }
        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                updateLocationUI(location)
            } else {
                requestFreshLocation()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to get last known location", Toast.LENGTH_SHORT).show()
        }
    }
    private fun requestFreshLocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
            )
        }
    }
    private fun updateLocationUI(location: Location) {
        val latitude = location.latitude
        val longitude = location.longitude
        val address = getLocationName(latitude, longitude)
        lati=latitude
        longi=longitude
        locationName=address
      editTextLocation.setText(address)

        /*
        editTextLocation.setOnClickListener({
            val uri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        })*/
    }
    private fun getLocationName(latitude: Double, longitude: Double): String {
        return try {
            val geocoder = Geocoder(this, Locale.getDefault())
            val addresses = geocoder.getFromLocation(latitude, longitude, 1)
            if (addresses != null && addresses.isNotEmpty()) {
                addresses[0].getAddressLine(0) // Full address
            } else {
                "Unknown location"
            }
        } catch (e: Exception) {
            e.printStackTrace()
            "Unable to fetch address"
        }
    }

    private fun validateInputs(spinnerVehicleType: Spinner, spinnerFuelType: Spinner, spinnerLiters: Spinner, editTextVehicleNumber: EditText, editTextLocation: EditText): Boolean {
        if (spinnerVehicleType.selectedItem.toString() == "Vehicle Type") {
            Toast.makeText(this, "Please select a vehicle type", Toast.LENGTH_SHORT).show()
            spinnerVehicleType.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return false
        }
        spinnerVehicleType.setBackgroundColor(resources.getColor(android.R.color.transparent))

        if (editTextVehicleNumber.text.toString().trim().isEmpty()) {
            editTextVehicleNumber.error = "Vehicle number is required"
            editTextVehicleNumber.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return false
        }
        editTextVehicleNumber.setBackgroundColor(resources.getColor(android.R.color.transparent))

        if (spinnerFuelType.selectedItem.toString() == "Fuel Type") {
            Toast.makeText(this, "Please select a fuel type", Toast.LENGTH_SHORT).show()
            spinnerFuelType.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return false
        }
        spinnerFuelType.setBackgroundColor(resources.getColor(android.R.color.transparent))

        if (spinnerLiters.selectedItem.toString() == "Liter Qty") {
            Toast.makeText(this, "Please select fuel quantity", Toast.LENGTH_SHORT).show()
            spinnerLiters.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return false
        }
        spinnerLiters.setBackgroundColor(resources.getColor(android.R.color.transparent))

       var liter = spinnerLiters.selectedItem.toString().toInt()
        amountTextView.setText("100 Rs per Liter : 100 * "+liter+" = "+(liter*100))

        if (editTextLocation.text.toString().trim().isEmpty()) {
            editTextLocation.error = "Location is required"
            editTextLocation.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return false
        }
        editTextLocation.setBackgroundColor(resources.getColor(android.R.color.transparent))
        return true
    }

    override fun onPaymentSuccess(paymentId: String?) {
        var obj= PetrolData(vehicle, vehicleNumber,fuel,liter,formattedDateTime,lati,longi,locationName,paymentId,totalAmount)
        //val itemsRef = database.reference.child("Petow").child(id).child("Petrol")
        val itemsRef = database.reference.child("Petow").child(id).child("Petrol")

        val newItemRef = itemsRef.push() // Generate a unique key for the item
        newItemRef.setValue(obj).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
                print.setText(obj.toString())
            startActivity(Intent(this@PetrolActivity, HistroyActivity::class.java))
            } else {
                Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onPaymentError(code: Int, response: String?) {
        Toast.makeText(this, "Payment Failed: $response", Toast.LENGTH_LONG).show()
    }
}
