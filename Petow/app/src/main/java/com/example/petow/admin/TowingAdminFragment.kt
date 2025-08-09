package com.example.petow.admin

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petow.R
import com.google.firebase.database.*

class TowingAdminFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var towingList: ArrayList<TowingDataForAdmin>
    private val TAG = "TowingAdminFragment"
    private lateinit var towingAdapter: TowingAdminAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_towing_admin, container, false)

        towingList = ArrayList()

        recyclerView = view.findViewById(R.id.towingRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        towingAdapter = TowingAdminAdapter(requireContext(), towingList)
        recyclerView.adapter = towingAdapter
        fetchTowingData()
        return view
    }

    private fun fetchTowingData() {
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow")
        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                towingList.clear()
                for (userSnapshot in snapshot.children) {
                    val userId = userSnapshot.key ?: continue
                    var name = "Unknown"
                    val personalDetailRef = userSnapshot.child("PersonalDetail")
                    for (detailSnapshot in personalDetailRef.children) {
                        name = detailSnapshot.child("fullName").getValue(String::class.java) ?: "Unknown"
                        break
                    }
                    val towingRef = userSnapshot.child("Towing")
                    for (towingSnapshot in towingRef.children) {
                        val orderId = towingSnapshot.key ?: ""
                        val vehicleType = towingSnapshot.child("vehicleType").getValue(String::class.java) ?: ""
                        val dateTime = towingSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                        val latitude = towingSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                        val longitude = towingSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                        val locationName = towingSnapshot.child("locationName").getValue(String::class.java) ?: ""
                        val paymentId = towingSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                        val totalAmount = towingSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0

                        val towingData = TowingDataForAdmin(name, orderId, userId, vehicleType, dateTime, latitude, longitude, locationName, paymentId, totalAmount)
                        towingList.add(towingData)
                    }
                }
                towingAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e(TAG, "Database error: ${error.message}")
            }
        })
    }
}
