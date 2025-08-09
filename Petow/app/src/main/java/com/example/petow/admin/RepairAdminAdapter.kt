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
import com.example.petow.admin.PetrolAdminAdapter.PetrolViewHolder
import com.google.firebase.database.FirebaseDatabase

class RepairAdminAdapter (
    private val context: Context,
    private val repairList: ArrayList<RepairDataForAdmin>
) : RecyclerView.Adapter<RepairAdminAdapter.RepairViewHolder>(){

    class RepairViewHolder (itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvAdminName)
        val userId: TextView = itemView.findViewById(R.id.tvAdminUserId)
        val bookingId: TextView = itemView.findViewById(R.id.tvAdminBookingId)
        val txnId: TextView = itemView.findViewById(R.id.tvAdminTxnId)
        val dateTime: TextView = itemView.findViewById(R.id.tvAdminDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAdminAmount)
        val location: TextView = itemView.findViewById(R.id.tvAdminLocation)
        val phone: TextView = itemView.findViewById(R.id.tvAdminPhone)
        val fuelTextView: TextView = itemView.findViewById(R.id.fuel)
        val issue: TextView = itemView.findViewById(R.id.tvAdminFuel)
        val callButton: Button = itemView.findViewById(R.id.btnAdminCall)
        val mapButton: Button = itemView.findViewById(R.id.btnAdminMap)
        val billButton: Button = itemView.findViewById(R.id.btnAdminBill)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepairViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol_admin, parent, false)
        return RepairViewHolder(view)
    }

    override fun getItemCount(): Int {
    return repairList.size
    }

    override fun onBindViewHolder(holder: RepairViewHolder, position: Int) {
        val repairData = repairList[position]
        holder.name.text = repairData.name
        holder.userId.text = repairData.userId
        holder.bookingId.text = repairData.orderId
        holder.txnId.text = repairData.paymentId
        holder.dateTime.text = repairData.dateTime
        holder.amount.text = repairData.totalAmount.toString()
        holder.location.text = repairData.locationName
        holder.phone.text = "Call: ${repairData.userId}"
        holder.fuelTextView.text="Problem : "
        holder.issue.text="${repairData.problem} "

        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(repairData.userId, repairData.orderId, position)
            true
        }
        /*
        holder.billButton.setOnClickListener {
            generateBill(petrolData)
        }*/

        holder.billButton.setOnClickListener {
            val intent = Intent(context, BillActivity::class.java)
            intent.putExtra("name", repairData.name)
            intent.putExtra("userId", repairData.userId)
            intent.putExtra("bookingId", repairData.orderId)
            intent.putExtra("txnId", repairData.paymentId)
            intent.putExtra("dateTime", repairData.dateTime)
            intent.putExtra("amount", repairData.totalAmount.toString())
            intent.putExtra("location", repairData.locationName)
            intent.putExtra("phone", repairData.userId)
            context.startActivity(intent)
        }


        holder.callButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:${repairData.userId}")
            context.startActivity(intent)
        }

        holder.mapButton.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:${repairData.latitude},${repairData.longitude}?q=${repairData.latitude},${repairData.longitude}(Delivery Location)")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            context.startActivity(mapIntent)
        }


    }
    private fun showDeleteConfirmationDialog(userId: String, orderId: String, position: Int) {
        val alertDialog = android.app.AlertDialog.Builder(context)
        alertDialog.setTitle("Delete Entry")
        alertDialog.setMessage("Are you sure you want to delete this entry?")
        alertDialog.setPositiveButton("Yes") { _, _ ->
            deleteItemFromFirebase(userId, orderId, position)
        }
        alertDialog.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        alertDialog.show()
    }
    private fun deleteItemFromFirebase(userId: String, orderId: String, position: Int) {
        val databaseRef = FirebaseDatabase.getInstance()
            .getReference("Petow")
            .child(userId)
            .child("Repair")
            .child(orderId)

        databaseRef.removeValue()
            .addOnSuccessListener {
                if (position < repairList.size) {
                    repairList.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, repairList.size)
                    Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to delete", Toast.LENGTH_SHORT).show()
            }
    }


}
