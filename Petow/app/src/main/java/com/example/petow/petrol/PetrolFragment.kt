package com.example.petow.petrol

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petow.R
import com.google.firebase.database.*

class PetrolFragment : Fragment() {
    private lateinit var databaseReference: DatabaseReference
    private lateinit var petrolList: ArrayList<PetrolDataOrderID>
    private lateinit var petrolAdapter: PetrolAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var sharedPreferences: SharedPreferences
    lateinit var id:String
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_petrol, container, false)

        sharedPreferences= requireContext().getSharedPreferences("Login", Context.MODE_PRIVATE)

        id = sharedPreferences.getString("userId","")!!

        petrolList = ArrayList()

        databaseReference = FirebaseDatabase.getInstance().getReference("Petow/"+id+"/Petrol")

        recyclerView = view.findViewById(R.id.rvPetrol)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        petrolAdapter = PetrolAdapter(requireContext(), petrolList, sharedPreferences)
        recyclerView.adapter = petrolAdapter
        fetchPetrolData()
        return view
    }

    private fun fetchPetrolData() {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                petrolList.clear()

                for (petrolSnapshot in snapshot.children) {
                    val orderId = petrolSnapshot.key ?: ""
                    val vehicleType = petrolSnapshot.child("vehicleType").getValue(String::class.java) ?: ""
                    val vehicleNumber = petrolSnapshot.child("vehicleNumber").getValue(String::class.java) ?: ""
                    val fuelType = petrolSnapshot.child("fuelType").getValue(String::class.java) ?: ""
                    val liter = petrolSnapshot.child("liter").getValue(Int::class.java) ?: 0
                    val dateTime = petrolSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                    val latitude = petrolSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                    val longitude = petrolSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                    val locationName = petrolSnapshot.child("locationName").getValue(String::class.java) ?: ""
                    val paymentId = petrolSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                    val totalAmount = petrolSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0

                    val petrolData = PetrolDataOrderID(orderId,"",
                        vehicleType, vehicleNumber, fuelType, liter, dateTime, latitude, longitude, locationName, paymentId
                    ,totalAmount)

                    petrolList.add(petrolData)
                }
                petrolAdapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "Error fetching data", error.toException())
            }
        })
    }
}
