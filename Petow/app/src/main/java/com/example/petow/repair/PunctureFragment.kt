package com.example.petow.repair

//puncture must be replaced with Repair everywhere.
import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import com.example.petow.R
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class PunctureFragment : Fragment() {
    private lateinit var databaseReference: DatabaseReference
    private lateinit var repairlList: ArrayList<RepairDataOrderID>
    private lateinit var repairAdapter: RepairAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var sharedPreferences: SharedPreferences
    lateinit var id:String

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_puncture, container, false)

        repairlList = ArrayList()
        sharedPreferences= requireContext().getSharedPreferences("Login", Context.MODE_PRIVATE)
        id = sharedPreferences.getString("userId","")!!

        databaseReference = FirebaseDatabase.getInstance().getReference("Petow/"+id+"/Repair")


        recyclerView = view.findViewById(R.id.rvRepair)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        repairAdapter = RepairAdapter(requireContext(),repairlList, sharedPreferences)
        recyclerView.adapter = repairAdapter
        fetchRepairData()
        return view
    }
    private fun fetchRepairData() {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                repairlList.clear()

                for (petrolSnapshot in snapshot.children) {
                    val orderId = petrolSnapshot.key ?: ""
                    val repairType = petrolSnapshot.child("repairType").getValue(String::class.java) ?: ""
                    val vehicleNumber = petrolSnapshot.child("vehicleNumber").getValue(String::class.java) ?: ""
                    val dateTime = petrolSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                    val latitude = petrolSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                    val longitude = petrolSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                    val locationName = petrolSnapshot.child("locationName").getValue(String::class.java) ?: ""
                    val paymentId = petrolSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                    val totalAmount = petrolSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0
                    val repairProblem = petrolSnapshot.child("problem").getValue(String::class.java) ?: ""

                    var repairData= RepairDataOrderID(orderId,
                        repairType,vehicleNumber,
                        repairProblem,
                        dateTime,latitude,longitude,locationName,paymentId,totalAmount)

                    repairlList.add(repairData)
                }
                repairAdapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "Error fetching data", error.toException())
            }
        })
    }
}


