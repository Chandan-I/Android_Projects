package com.example.petow.towing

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

class TowingFragment : Fragment() {
    private lateinit var databaseReference: DatabaseReference
    private lateinit var towingList: ArrayList<TowingDataOrderID>
    private lateinit var towingAdapter: TowingAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var id: String

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_towing, container, false)

        // Initialize SharedPreferences
        sharedPreferences = requireContext().getSharedPreferences("Login", Context.MODE_PRIVATE)
        id = sharedPreferences.getString("userId", "") ?: ""

        Log.d("TowingFragment", "User ID: $id") // Debugging userId

        // Initialize RecyclerView and Adapter
        towingList = ArrayList()
        recyclerView = view.findViewById(R.id.rvTowing)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        towingAdapter = TowingAdapter(requireContext(), towingList, sharedPreferences)
        recyclerView.adapter = towingAdapter

        // Initialize Database Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Petow/$id/Towing")
        Log.d("TowingFragment", "Database Path: Petow/$id/Towing") // Debugging database path

        fetchTowingData()

        return view
    }

    private fun fetchTowingData() {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                towingList.clear()

                if (!snapshot.exists()) {
                    Log.d("TowingFragment", "No data found for Towing")
                    return
                }

                for (towingSnapshot in snapshot.children) {
                    val orderId = towingSnapshot.key ?: ""
                    val vehicleType = towingSnapshot.child("vehicleType").getValue(String::class.java) ?: ""
                    val vehicleNumber = towingSnapshot.child("vehicleNumber").getValue(String::class.java) ?: ""
                    val pickLocation = towingSnapshot.child("pickLocation").getValue(String::class.java) ?: ""
                    val dateTime = towingSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                    val latitude = towingSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                    val longitude = towingSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                    val paymentId = towingSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                    val totalAmount = towingSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0

                    val towingData = TowingDataOrderID(orderId, id, vehicleType, vehicleNumber, pickLocation, dateTime, latitude, longitude, paymentId, totalAmount)

                    Log.d("TowingFragment", "Fetched: $towingData") // Debugging fetched data
                    towingList.add(towingData)
                }

                // Update Adapter and RecyclerView
                towingAdapter.notifyDataSetChanged()
                recyclerView.adapter = towingAdapter
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "Error fetching data", error.toException())
            }
        })
    }
}




/*
package com.example.petow.towing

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

class TowingFragment : Fragment() {
    private lateinit var databaseReference: DatabaseReference
    private lateinit var towingList: ArrayList<TowingDataOrderID>
    private lateinit var towingAdapter: TowingAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var id: String

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_towing, container, false)

        sharedPreferences = requireContext().getSharedPreferences("Login", Context.MODE_PRIVATE)
        id = sharedPreferences.getString("userId", "")!!

        towingList = ArrayList()
        databaseReference = FirebaseDatabase.getInstance().getReference("Petow/$id/Towing")

        recyclerView = view.findViewById(R.id.rvTowing)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        towingAdapter = TowingAdapter(requireContext(), towingList, sharedPreferences)
        recyclerView.adapter = towingAdapter

        fetchTowingData()
        return view
    }

    private fun fetchTowingData() {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                towingList.clear()

                for (towingSnapshot in snapshot.children) {
                    val orderId = towingSnapshot.key ?: ""
                    val vehicleType = towingSnapshot.child("vehicleType").getValue(String::class.java) ?: ""
                    val vehicleNumber = towingSnapshot.child("vehicleNumber").getValue(String::class.java) ?: ""
                    val pickLocation = towingSnapshot.child("pickLocation").getValue(String::class.java) ?: ""
                    val dateTime = towingSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                    val latitude = towingSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                    val longitude = towingSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                    val paymentId = towingSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                    val totalAmount = towingSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0

                    val towingData = TowingDataOrderID(orderId, "", vehicleType, vehicleNumber, pickLocation, dateTime, latitude, longitude, paymentId, totalAmount)
                    towingList.add(towingData)
                }
                towingAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "Error fetching data", error.toException())
            }
        })
    }
}
*/
