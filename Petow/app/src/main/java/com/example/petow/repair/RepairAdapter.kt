package com.example.petow.repair

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.petow.R
import com.google.firebase.database.FirebaseDatabase

class RepairAdapter (
    private val context: Context,
    private val repairList: ArrayList<RepairDataOrderID>,
    private val sharedPreferences: SharedPreferences
) : RecyclerView.Adapter<RepairAdapter.RepairViewHolder>(){

    class RepairViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bookingId: TextView = itemView.findViewById(R.id.tvBookingId)
        val txnId: TextView = itemView.findViewById(R.id.tvTxnId)
        val dateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAmount)
        val location: TextView = itemView.findViewById(R.id.tvLocation)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepairViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol, parent, false)
        return RepairViewHolder(view)
    }

    override fun onBindViewHolder(holder: RepairViewHolder, position: Int) {
        val repair = repairList[position]
        holder.bookingId.text = repair.orderId
        holder.txnId.text = repair.paymentId ?: "N/A"
        holder.dateTime.text = repair.dateTime
        holder.amount.text = repair.totalAmount.toString()

        holder.location.text = repair.locationName

        holder.itemView.setOnClickListener {
            showDetailsDialog(context, repair)
        }

        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(repair.orderId)
            true
        }
    }

    override fun getItemCount(): Int {
        return repairList.size
    }

    private fun showDetailsDialog(context: Context, repair: RepairDataOrderID) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_repair_details, null)

        val dialog = AlertDialog.Builder(context)
            .setView(dialogView)
            .setTitle("Petrol Booking Details")
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .create()

        fun setText(viewId: Int, text: String?) {
            dialogView.findViewById<TextView>(viewId)?.text = text ?: "N/A"
        }
        setText(R.id.tvOrderIdRepair,repair.orderId)
        setText(R.id.tvVehicleTypeRepair, repair.repairType)
        setText(R.id.tvVehicleNumberRepair, repair.vehicleNumber)
        setText(R.id.tvRepairProblem, repair.problem)
        setText(R.id.tvDateTimeRepair, repair.dateTime)
        setText(R.id.tvLatitudeRepair, repair.latitude.toString())
        setText(R.id.tvLongitudeRepair, repair.longitude.toString())
        setText(R.id.tvLocationRepair, repair.locationName)
        setText(R.id.tvPaymentIdRepair, repair.paymentId)
        setText(R.id.tvTotalAmountRepair, repair.totalAmount.toString())
        dialog.show()
    }
    private fun showDeleteConfirmationDialog(orderId: String) {
        AlertDialog.Builder(context)
            .setTitle("Delete Confirmation")
            .setMessage("Are you sure you want to delete this booking?")
            .setPositiveButton("Delete") { _, _ ->
                deleteItemFromFirebase(orderId)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteItemFromFirebase(orderId: String) {
        val id = sharedPreferences.getString("userId","")!!
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow/"+id+"/Repair/$orderId")
        databaseRef.removeValue().addOnSuccessListener {
            val index = repairList.indexOfFirst { it.orderId == orderId }

            if (index != -1) {
                repairList.removeAt(index)
                notifyItemRemoved(index)
                notifyItemRangeChanged(index, repairList.size)
            } else {
                notifyDataSetChanged()
            }
            Toast.makeText(context, "Booking Deleted Successfully", Toast.LENGTH_SHORT).show()
        }.addOnFailureListener {
            Toast.makeText(context, "Failed to Delete Booking", Toast.LENGTH_SHORT).show()
        }
    }
}