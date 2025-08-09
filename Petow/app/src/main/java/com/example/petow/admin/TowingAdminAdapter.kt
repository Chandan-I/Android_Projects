package com.example.petow.admin

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.petow.R
import com.google.firebase.database.FirebaseDatabase

class TowingAdminAdapter(
    private val context: Context,
    private val towingList: ArrayList<TowingDataForAdmin>
) : RecyclerView.Adapter<TowingAdminAdapter.TowingViewHolder>() {

    class TowingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvAdminName)
        val userId: TextView = itemView.findViewById(R.id.tvAdminUserId)
        val bookingId: TextView = itemView.findViewById(R.id.tvAdminBookingId)
        val txnId: TextView = itemView.findViewById(R.id.tvAdminTxnId)
        val dateTime: TextView = itemView.findViewById(R.id.tvAdminDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAdminAmount)
        val location: TextView = itemView.findViewById(R.id.tvAdminLocation)
        val phone: TextView = itemView.findViewById(R.id.tvAdminPhone)
        val vehicle: TextView = itemView.findViewById(R.id.tvAdminFuel)
        val callButton: Button = itemView.findViewById(R.id.btnAdminCall)
        val mapButton: Button = itemView.findViewById(R.id.btnAdminMap)
        val billButton: Button = itemView.findViewById(R.id.btnAdminBill)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TowingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol_admin, parent, false)
        return TowingViewHolder(view)
    }

    override fun onBindViewHolder(holder: TowingViewHolder, position: Int) {
        val towingData = towingList[position]
        holder.name.text = towingData.name
        holder.userId.text = towingData.userId
        holder.bookingId.text = towingData.orderId
        holder.txnId.text = towingData.paymentId
        holder.dateTime.text = towingData.dateTime
        holder.amount.text = towingData.totalAmount.toString()
        holder.location.text = towingData.locationName
        holder.phone.text = "Call: ${towingData.userId}"
        holder.vehicle.text = towingData.vehicleType

        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(towingData.userId, towingData.orderId, position)
            true
        }

        holder.billButton.setOnClickListener {
            val intent = Intent(context, BillActivity::class.java)
            intent.putExtra("name", towingData.name)
            intent.putExtra("userId", towingData.userId)
            intent.putExtra("bookingId", towingData.orderId)
            intent.putExtra("txnId", towingData.paymentId)
            intent.putExtra("dateTime", towingData.dateTime)
            intent.putExtra("amount", towingData.totalAmount.toString())
            intent.putExtra("location", towingData.locationName)
            intent.putExtra("phone", towingData.userId)
            context.startActivity(intent)
        }

        holder.callButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:${towingData.userId}")
            context.startActivity(intent)
        }

        holder.mapButton.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:${towingData.latitude},${towingData.longitude}?q=${towingData.latitude},${towingData.longitude}(Delivery Location)")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                setPackage("com.google.android.apps.maps")
            }
            context.startActivity(mapIntent)
        }
    }

    override fun getItemCount(): Int = towingList.size

    private fun showDeleteConfirmationDialog(userId: String, orderId: String, position: Int) {
        val alertDialog = android.app.AlertDialog.Builder(context)
        alertDialog.setTitle("Delete Entry")
        alertDialog.setMessage("Are you sure you want to delete this entry?")
        alertDialog.setPositiveButton("Yes") { _, _ ->
            moveDataBeforeDelete(userId, orderId, position)
        }
        alertDialog.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        alertDialog.show()
    }

    private fun moveDataBeforeDelete(userId: String, orderId: String, position: Int) {
        val sourceRef = FirebaseDatabase.getInstance()
            .getReference("Petow")
            .child(userId)
            .child("Towing")
            .child(orderId)

        val destinationRef = FirebaseDatabase.getInstance()
            .getReference("DeletedEntries")
            .child(userId)
            .child("Towing")
            .child(orderId)

        sourceRef.get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val orderData = snapshot.value
                destinationRef.setValue(orderData).addOnSuccessListener {
                    sourceRef.removeValue().addOnSuccessListener {
                        if (position < towingList.size) {
                            towingList.removeAt(position)
                            notifyItemRemoved(position)
                            notifyItemRangeChanged(position, towingList.size)
                            Toast.makeText(context, "Moved to Deleted Entries", Toast.LENGTH_SHORT).show()
                        }
                    }.addOnFailureListener {
                        Toast.makeText(context, "Failed to delete from Petow", Toast.LENGTH_SHORT).show()
                    }
                }.addOnFailureListener {
                    Toast.makeText(context, "Failed to move data", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Data not found", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(context, "Error retrieving data", Toast.LENGTH_SHORT).show()
        }
    }
}
