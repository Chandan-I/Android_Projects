package com.example.petow.towing

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.petow.HistroyActivity
import com.example.petow.R
import com.example.petow.petrol.PetrolActivity
import com.example.petow.petrol.PetrolData
import com.google.android.gms.location.*
import com.google.firebase.database.FirebaseDatabase
import com.razorpay.Checkout
import com.razorpay.PaymentResultListener
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class TowingActivity : AppCompatActivity(), PaymentResultListener {
    private lateinit var vehicle: String
    private lateinit var vehicleNumber: String
    private var lati: Double = 0.0
    private var longi: Double = 0.0
    private lateinit var pickLocation: String
    private lateinit var amountTextView: TextView
    private var amount = 500
    private var totalAmount = 0.0
    private lateinit var formattedDateTime: String
    private var id: String = ""
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationRequest: LocationRequest
    private lateinit var locationCallback: LocationCallback
    private lateinit var editTextLocation: EditText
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
        setContentView(R.layout.activity_towing)

        val spinnerVehicleType = findViewById<Spinner>(R.id.spinnerTowingVehicleType)
        val editTextVehicleNumber = findViewById<EditText>(R.id.editTextTowingVehicleNumber)
        editTextLocation = findViewById(R.id.editPickLocation)
        val buttonSubmit = findViewById<Button>(R.id.buttonTowingSubmit)
        val locationBtn = findViewById<Button>(R.id.getTowingLocation)
        amountTextView = findViewById(R.id.towingAmount)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        database = FirebaseDatabase.getInstance()
        sharedPreferences = this.getSharedPreferences("Login", Context.MODE_PRIVATE)

        val name = sharedPreferences.getString("userName", "")
        id = sharedPreferences.getString("userId", "")!!

        val vehicleTypes = arrayOf("Vehicle Type", "Bike", "Scooter", "Car", "Truck")
        setAdapter(spinnerVehicleType, vehicleTypes)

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
            if (validateInputs(spinnerVehicleType, editTextVehicleNumber, editTextLocation)) {
                vehicle = spinnerVehicleType.selectedItem.toString()
                vehicleNumber = editTextVehicleNumber.text.toString()

                val currentTimeMillis = System.currentTimeMillis()
                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                formattedDateTime = dateFormat.format(Date(currentTimeMillis))
                amount = 500 // Fixed towing charge
                val visitingAmount = 50
                totalAmount = (amount + visitingAmount).toDouble()

                val dialogView = layoutInflater.inflate(R.layout.custom_petrol_dialog, null)
                val dialog = android.app.AlertDialog.Builder(this)
                    .setView(dialogView)
                    .setCancelable(false)
                    .create()

                val userIdTextView = dialogView.findViewById<TextView>(R.id.userIdTextView)
                val locationTextView = dialogView.findViewById<TextView>(R.id.locationTextView)
                val amountTextView = dialogView.findViewById<TextView>(R.id.amountTextView)
                val visitingTextView = dialogView.findViewById<TextView>(R.id.visitingTextView)
                val totalTextView = dialogView.findViewById<TextView>(R.id.totalTextView)
                val proceedToPayButton = dialogView.findViewById<Button>(R.id.proceedToPayButton)
                val cancelButton = dialogView.findViewById<Button>(R.id.cancelButton)

                userIdTextView.text = id
                locationTextView.text = pickLocation
                amountTextView.text = "₹$amount"
                visitingTextView.text = "₹$visitingAmount"
                totalTextView.text = "₹$totalAmount"

                proceedToPayButton.setOnClickListener {
                    Toast.makeText(this, "Proceeding to Payment...", Toast.LENGTH_SHORT).show()
                    val co = Checkout()
                    co.setKeyID("rzp_test_18iS1PyPcRVDY4")
                    try {
                        val options = JSONObject()
                        val totalInPaisa = totalAmount * 100
                        options.put("name", name)
                        options.put("description", "Towing Service")
                        options.put("currency", "INR")
                        options.put("amount", "$totalInPaisa")
                        options.put("prefill.email", "")
                        options.put("prefill.contact", id)
                        co.open(this@TowingActivity, options)
                    } catch (e: Exception) {
                        Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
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
        pickLocation=address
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

    private fun validateInputs(spinnerVehicleType: Spinner, editTextVehicleNumber: EditText, editTextLocation: EditText): Boolean {
        if (spinnerVehicleType.selectedItem.toString() == "Vehicle Type") {
            Toast.makeText(this, "Please select a vehicle type", Toast.LENGTH_SHORT).show()
            return false
        }
        if (editTextVehicleNumber.text.toString().trim().isEmpty()) {
            editTextVehicleNumber.error = "Vehicle number is required"
            return false
        }
        if (editTextLocation.text.toString().trim().isEmpty()) {
            editTextLocation.error = "Location is required"
            return false
        }
        return true
    }

    override fun onPaymentSuccess(paymentId: String?) {
        val obj = TowingData(
            vehicle, vehicleNumber, pickLocation, formattedDateTime,
            lati, longi, paymentId, totalAmount
        )

        val itemsRef = database.reference.child("Petow").child(id).child("Towing") // Correct path
        val newItemRef = itemsRef.push() // Generate a unique key

        newItemRef.setValue(obj).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Towing request added successfully", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@TowingActivity, HistroyActivity::class.java))
            } else {
                Toast.makeText(this, "Failed to add towing request", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onPaymentError(code: Int, response: String?) {
        Toast.makeText(this, "Payment Failed: $response", Toast.LENGTH_LONG).show()
    }


}
