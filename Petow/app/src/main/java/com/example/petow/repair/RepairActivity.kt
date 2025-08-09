package com.example.petow.repair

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
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.petow.HistroyActivity
import com.example.petow.R
import com.google.android.gms.location.*
import com.google.firebase.database.FirebaseDatabase
import com.razorpay.Checkout
import com.razorpay.PaymentResultListener
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class RepairActivity : AppCompatActivity(), PaymentResultListener {
    private lateinit var repairTypeSpinner: Spinner
    private lateinit var repairProblemSpinner: Spinner
    private lateinit var repairVehicleNumber: EditText
    private lateinit var repairLocation: EditText
    private lateinit var getRepairLocation: Button
    private lateinit var repairSubmit: Button
    private lateinit var repairAmount: TextView
    private lateinit var repairPrint: TextView

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var database: FirebaseDatabase
    private lateinit var sharedPreferences: SharedPreferences

    private var totalAmount: Double = 0.0
    private var lati: Double = 0.0
    private var longi: Double = 0.0
    private lateinit var locationName: String
    private lateinit var formattedDateTime: String
    private var userId: String = ""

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
        setContentView(R.layout.activity_repair)

        repairTypeSpinner = findViewById(R.id.repairType)
        repairProblemSpinner = findViewById(R.id.repairProblem)
        repairVehicleNumber = findViewById(R.id.repairVehicleNumber)
        repairLocation = findViewById(R.id.repairLocation)
        getRepairLocation = findViewById(R.id.getRepairLocation)
        repairSubmit = findViewById(R.id.repairSubmit)
        repairAmount = findViewById(R.id.repairAmount)
        repairPrint = findViewById(R.id.repairPrint)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        database = FirebaseDatabase.getInstance()
        sharedPreferences = this.getSharedPreferences("Login", Context.MODE_PRIVATE)
        userId = sharedPreferences.getString("userId", "") ?: ""
        val name = sharedPreferences.getString("userName","")

        setupSpinners()

        getRepairLocation.setOnClickListener {
            locationPermissionRequest.launch(
                arrayOf(
                           Manifest.permission.ACCESS_FINE_LOCATION,
                     Manifest.permission.ACCESS_COARSE_LOCATION
                 )
             )
         }

         repairSubmit.setOnClickListener {
             if (validateInputs()) {

                if (repairTypeSpinner.selectedItem.toString()=="Bike") {
                    totalAmount= 100.0
                }else if (repairTypeSpinner.selectedItem.toString()=="Bike")
                {
                    totalAmount= 200.0
                }else{
                    totalAmount= 500.0
                }

                 val dialogView = layoutInflater.inflate(R.layout.custom_repair_dialog, null)
                 val dialog = android.app.AlertDialog.Builder(this)
                     .setView(dialogView)
                     .setCancelable(false)
                     .create()
                 val repairTypeTextView = dialogView.findViewById<TextView>(R.id.repairTypeTextView)
                 val repairLocationTextView = dialogView.findViewById<TextView>(R.id.repairLocationTextView)
                 val repairVehicleTextView = dialogView.findViewById<TextView>(R.id.repairVehicleTextView)
                 val repairIssueTextView = dialogView.findViewById<TextView>(R.id.repairIssueTextView)
                 val repairTotalTextView = dialogView.findViewById<TextView>(R.id.repairTotalTextView)
                 val repairProceedToPayButton = dialogView.findViewById<Button>(R.id.repairProceedToPayButton)
                 val repairCancelButton = dialogView.findViewById<Button>(R.id.repairCancelButton)


                 repairTypeTextView.text =repairTypeSpinner.selectedItem.toString()
                 repairIssueTextView.text= repairProblemSpinner.selectedItem.toString()
                 repairLocationTextView.text = "$locationName"
                 repairVehicleTextView.text = repairVehicleNumber.text.toString()
                 repairTotalTextView.text="₹$totalAmount"


                 repairProceedToPayButton.setOnClickListener {
                     Toast.makeText(this, "Proceeding to Payment...", Toast.LENGTH_SHORT).show()
                     val co = Checkout()
                     co.setKeyID("rzp_test_18iS1PyPcRVDY4")
                     try {
                         val currentTimeMillis = System.currentTimeMillis()
                         val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                         formattedDateTime = dateFormat.format(Date(currentTimeMillis))

                         val options = JSONObject()
                         val totalInPaisa=totalAmount*100
                         options.put("name", name)
                         options.put("description", repairProblemSpinner.selectedItem.toString())
                         options.put("currency", "INR")
                         options.put("amount", ""+totalInPaisa)
                         options.put("prefill.email", "")
                         options.put("prefill.contact", userId)//id
                         co.open(this@RepairActivity, options)
                     } catch (e: Exception) {
                         Toast.makeText(this, "Error: " + e.message, Toast.LENGTH_LONG).show()
                         e.printStackTrace()
                     }
                     dialog.dismiss()
                 }

                 repairCancelButton.setOnClickListener {
                     dialog.dismiss()
                 }
                 dialog.show()
             }
         }
     }
     private fun setupSpinners() {
         val repairTypes = arrayOf("Select Repair Type", "Bike", "Car", "Truck","Bus")
         val repairProblems = arrayOf(
             "Select Problem",
             "Engine Issue",
             "Battery Dead",
             "Flat Tire",
             "Brake Failure",
             "Overheating",
             "Oil Leak",
             "Clutch Problem",
             "Headlight/Taillight Issue",
             "Windshield Wiper Malfunction",
             "Radiator Problem",
             "AC/Heater Malfunction",
             "Coolant Leak"
             )

         setAdapter(repairTypeSpinner, repairTypes)
         setAdapter(repairProblemSpinner, repairProblems)
    }

    private fun setAdapter(spinner: Spinner, items: Array<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun validateInputs(): Boolean {
        if (repairTypeSpinner.selectedItem.toString() == "Select Repair Type") {
            showToast("Please select a repair type")
            return false
        }
        if (repairProblemSpinner.selectedItem.toString() == "Select Problem") {
            showToast("Please select a problem")
            return false
        }
        if (repairVehicleNumber.text.toString().trim().isEmpty()) {
            repairVehicleNumber.error = "Vehicle number is required"
            return false
        }
        if (repairLocation.text.toString().trim().isEmpty()) {
            repairLocation.error = "Location is required"
            return false
        }
        totalAmount = 500.0  // Default repair charge
        repairAmount.text = "Estimated Cost: ₹$totalAmount"
        return true
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun checkLocationEnabled() {
        val locationManager = getSystemService(LOCATION_SERVICE) as LocationManager
        if (!locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) &&
            !locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
        ) {
            showToast("Please enable location services")
        } else {
            getCurrentLocation()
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
            showToast("Location permission denied")
            return
        }
        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                updateLocationUI(location)
            }
        }.addOnFailureListener {
            showToast("Failed to get location")
        }
    }

    private fun updateLocationUI(location: Location) {
        lati = location.latitude
        longi = location.longitude
        locationName = getLocationName(lati, longi)
        repairLocation.setText(locationName)
    }

    private fun getLocationName(latitude: Double, longitude: Double): String {
        return try {
            val geocoder = Geocoder(this, Locale.getDefault())
            val addresses = geocoder.getFromLocation(latitude, longitude, 1)
            if (!addresses.isNullOrEmpty()) {
                addresses[0].getAddressLine(0) ?: "Unknown location"
            } else {
                "Unknown location"
            }
        } catch (e: Exception) {
            e.printStackTrace()
            "Unable to fetch address"
        }
    }




    private fun initiatePayment() {
        val co = Checkout()
        co.setKeyID("rzp_test_18iS1PyPcRVDY4")
        try {
            val options = JSONObject()
            options.put("name", "Car Repair Service")
            options.put("description", repairTypeSpinner.selectedItem.toString())
            options.put("currency", "INR")
            options.put("amount", (totalAmount * 100).toInt().toString())
            co.open(this, options)
        } catch (e: Exception) {
            showToast("Payment error: ${e.message}")
        }
    }

    override fun onPaymentSuccess(paymentId: String?) {
        showToast("Payment Successful! Transaction ID: $paymentId")
        var repairData= RepairData(
            repairTypeSpinner.selectedItem.toString(),
            repairVehicleNumber.text.toString(),
            repairProblemSpinner.selectedItem.toString(),
            formattedDateTime,lati,longi,repairLocation.text.toString(),paymentId,totalAmount)

        val repairRef = database.reference.child("Petow").child(userId).child("Repair")
        repairRef.push().setValue(repairData).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
                repairPrint.setText(repairData.toString())
                startActivity(Intent(this@RepairActivity, HistroyActivity::class.java))
            } else {
                showToast("Failed to submit request")
            }
        }
        startActivity(Intent(this, HistroyActivity::class.java))
    }

    override fun onPaymentError(code: Int, response: String?) {
        showToast("Payment Failed: $response")
    }
}
