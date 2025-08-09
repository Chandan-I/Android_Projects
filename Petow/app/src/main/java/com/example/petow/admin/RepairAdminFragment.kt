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
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class RepairAdminFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var repairList: ArrayList<RepairDataForAdmin>
    private val TAG = "RepairAdminFragment"
    private lateinit var repairAdapter: RepairAdminAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view= inflater.inflate(R.layout.fragment_repair_admin, container, false)

        repairList = ArrayList()
        recyclerView = view.findViewById(R.id.repairRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        repairAdapter= RepairAdminAdapter(requireContext(), repairList)
        recyclerView.adapter = repairAdapter
        fetchPetrolData()
        return view
    }

    private fun fetchPetrolData() {
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow")
        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                repairList.clear()
                for (userSnapshot in snapshot.children) {
                    val userId = userSnapshot.key ?: continue
                    var name = "Unknown"
                    val personalDetailRef = userSnapshot.child("PersonalDetail")
                    for (detailSnapshot in personalDetailRef.children) {
                        name = detailSnapshot.child("fullName").getValue(String::class.java) ?: "Unknown"
                        break
                    }
                    val petrolRef = userSnapshot.child("Repair")
                    for (petrolSnapshot in petrolRef.children) {
                        val orderId = petrolSnapshot.key ?: ""
                        val repairType = petrolSnapshot.child("repairType").getValue(String::class.java) ?: ""
                        val vehicleNumber = petrolSnapshot.child("vehicleNumber").getValue(String::class.java) ?: ""
                        val problem = petrolSnapshot.child("problem").getValue(String::class.java) ?: ""
                        val dateTime = petrolSnapshot.child("dateTime").getValue(String::class.java) ?: ""
                        val latitude = petrolSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                        val longitude = petrolSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                        val locationName = petrolSnapshot.child("locationName").getValue(String::class.java) ?: ""
                        val paymentId = petrolSnapshot.child("paymentId").getValue(String::class.java) ?: ""
                        val totalAmount = petrolSnapshot.child("totalAmount").getValue(Double::class.java) ?: 0.0

                        val petrolData = RepairDataForAdmin(name,
                            orderId, userId, repairType, vehicleNumber, problem,
                            dateTime, latitude, longitude, locationName, paymentId, totalAmount
                        )
                        repairList.add(petrolData)
                    }
                }
                repairAdapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e(TAG, "Database error: ${error.message}")
            }
        })
    }
}