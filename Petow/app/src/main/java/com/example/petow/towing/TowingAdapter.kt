package com.example.petow.towing

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.petow.R
import com.google.firebase.database.FirebaseDatabase

class TowingAdapter(
    private val context: Context,
    private val towingList: ArrayList<TowingDataOrderID>,
    private val sharedPreferences: SharedPreferences
) : RecyclerView.Adapter<TowingAdapter.TowingViewHolder>() {

    class TowingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bookingId: TextView = itemView.findViewById(R.id.tvBookingId)
        val dateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAmount)
        val location: TextView = itemView.findViewById(R.id.tvLocation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TowingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol, parent, false)
        return TowingViewHolder(view)
    }

    override fun onBindViewHolder(holder: TowingViewHolder, position: Int) {
        val towing = towingList[position]
        holder.bookingId.text = towing.orderId
        holder.dateTime.text = towing.dateTime
        holder.amount.text = towing.totalAmount.toString()
        holder.location.text = towing.pickLocation

        holder.itemView.setOnClickListener {
            showDetails(context, towing)
        }
        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(towing.orderId, position)
            true
        }
    }

    override fun getItemCount(): Int {
        return towingList.size
    }

    private fun showDetails(context: Context, towing: TowingDataOrderID) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_towing_details, null)

        val dialog = AlertDialog.Builder(context)
            .setView(dialogView)
            .setTitle("Towing Booking Details")
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .create()

        fun setText(viewId: Int, text: String?) {
            dialogView.findViewById<TextView>(viewId)?.text = text ?: "N/A"
        }

        setText(R.id.tvOrderIdTowing, towing.orderId)
        setText(R.id.tvVehicleTypeTowing, towing.vehicleType)
        setText(R.id.tvVehicleNumberTowing, towing.vehicleNumber)
        setText(R.id.tvPickupLocationTowing, towing.pickLocation)
        setText(R.id.tvDateTimeTowing, towing.dateTime)
        setText(R.id.tvLatitudeTowing, towing.latitude.toString())
        setText(R.id.tvLongitudeTowing, towing.longitude.toString())
        setText(R.id.tvPaymentIdTowing, towing.paymentId)
        setText(R.id.tvTotalAmountTowing, towing.totalAmount.toString())

        dialog.show()
    }

    private fun showDeleteConfirmationDialog(orderId: String, position: Int) {
        AlertDialog.Builder(context)
            .setTitle("Delete Confirmation")
            .setMessage("Are you sure you want to delete this towing booking?")
            .setPositiveButton("Delete") { _, _ ->
                deleteItemFromFirebase(orderId, position)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteItemFromFirebase(orderId: String, position: Int) {
        val id = sharedPreferences.getString("userId", "")!!
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow/$id/Towing").child(orderId)
        databaseRef.removeValue().addOnSuccessListener {
            towingList.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, towingList.size)
            Toast.makeText(context, "Towing Booking Deleted Successfully", Toast.LENGTH_SHORT).show()
        }.addOnFailureListener { exception ->
            Log.e("FirebaseDelete", "Failed to delete: ${exception.message}", exception)
            Toast.makeText(context, "Failed to Delete Booking", Toast.LENGTH_SHORT).show()
        }
    }
}
