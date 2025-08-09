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
import com.example.petow.petrol.PetrolAdapter
import com.example.petow.petrol.PetrolDataOrderID
import com.google.firebase.database.*

class PetrolAdminFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var petrolList: ArrayList<PetrolDataForAdmin>
    private val TAG = "PetrolAdminFragment"
    private lateinit var petrolAdapter: PetrolAdminAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_petrol_admin, container, false)

        petrolList = ArrayList()

        recyclerView = view.findViewById(R.id.petrolRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        petrolAdapter = PetrolAdminAdapter(requireContext(), petrolList)
        recyclerView.adapter = petrolAdapter
        fetchPetrolData()
        return view
    }

    private fun fetchPetrolData() {
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow")
        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                petrolList.clear()
                for (userSnapshot in snapshot.children) {
                    val userId = userSnapshot.key ?: continue
                    var name = "Unknown"
                    val personalDetailRef = userSnapshot.child("PersonalDetail")
                    for (detailSnapshot in personalDetailRef.children) {
                        name = detailSnapshot.child("fullName").getValue(String::class.java) ?: "Unknown"
                        break
                    }
                    val petrolRef = userSnapshot.child("Petrol")
                    for (petrolSnapshot in petrolRef.children) {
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
                        val petrolData = PetrolDataForAdmin(name,
                            orderId, userId, vehicleType, vehicleNumber, fuelType, liter,
                            dateTime, latitude, longitude, locationName, paymentId, totalAmount
                        )
                        petrolList.add(petrolData)
                    }
                }
                 petrolAdapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e(TAG, "Database error: ${error.message}")
            }
        })
    }
}
