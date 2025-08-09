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
import com.example.petow.HistroyActivity
import com.example.petow.R
import com.google.firebase.database.FirebaseDatabase

class PetrolAdminAdapter(
    private val context: Context,
    private val petrolList: ArrayList<PetrolDataForAdmin>
) : RecyclerView.Adapter<PetrolAdminAdapter.PetrolViewHolder>() {
    class PetrolViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvAdminName)
        val userId: TextView = itemView.findViewById(R.id.tvAdminUserId)
        val bookingId: TextView = itemView.findViewById(R.id.tvAdminBookingId)
        val txnId: TextView = itemView.findViewById(R.id.tvAdminTxnId)
        val dateTime: TextView = itemView.findViewById(R.id.tvAdminDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAdminAmount)
        val location: TextView = itemView.findViewById(R.id.tvAdminLocation)
        val phone: TextView = itemView.findViewById(R.id.tvAdminPhone)
        val fuel: TextView = itemView.findViewById(R.id.tvAdminFuel)
        val callButton: Button = itemView.findViewById(R.id.btnAdminCall)
        val mapButton: Button = itemView.findViewById(R.id.btnAdminMap)
        val billButton: Button = itemView.findViewById(R.id.btnAdminBill)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetrolViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol_admin, parent, false)
        return PetrolViewHolder(view)
    }
    override fun onBindViewHolder(holder: PetrolViewHolder, position: Int) {
        val petrolData = petrolList[position]
        holder.name.text = petrolData.name
        holder.userId.text = petrolData.userId
        holder.bookingId.text = petrolData.orderId
        holder.txnId.text = petrolData.paymentId
        holder.dateTime.text = petrolData.dateTime
        holder.amount.text = petrolData.totalAmount.toString()
        holder.location.text = petrolData.locationName
        holder.phone.text = "Call: ${petrolData.userId}"
        holder.fuel.text="${petrolData.fuelType} (${petrolData.liter} L)"

        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(petrolData.userId, petrolData.orderId, position)
            true
        }

        /*
        holder.billButton.setOnClickListener {
            generateBill(petrolData)
        }*/

        holder.billButton.setOnClickListener {
            val intent = Intent(context, BillActivity::class.java)
            intent.putExtra("name", petrolData.name)
            intent.putExtra("userId", petrolData.userId)
            intent.putExtra("bookingId", petrolData.orderId)
            intent.putExtra("txnId", petrolData.paymentId)
            intent.putExtra("dateTime", petrolData.dateTime)
            intent.putExtra("amount", petrolData.totalAmount.toString())
            intent.putExtra("location", petrolData.locationName)
            intent.putExtra("phone", petrolData.userId)
            context.startActivity(intent)
        }


        holder.callButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:${petrolData.userId}")
            context.startActivity(intent)
        }
        holder.mapButton.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:${petrolData.latitude},${petrolData.longitude}?q=${petrolData.latitude},${petrolData.longitude}(Delivery Location)")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                setPackage("com.google.android.apps.maps")
            }
            context.startActivity(mapIntent)
        }
    }

    override fun getItemCount(): Int = petrolList.size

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
            .child("Petrol")
            .child(orderId)

        val destinationRef = FirebaseDatabase.getInstance()
            .getReference("DeletedEntries")
            .child(userId)
            .child("Petrol")
            .child(orderId)

        sourceRef.get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val orderData = snapshot.value

                destinationRef.setValue(orderData).addOnSuccessListener {

                    sourceRef.removeValue().addOnSuccessListener {
                        if (position < petrolList.size) {
                            petrolList.removeAt(position)
                            notifyItemRemoved(position)
                            notifyItemRangeChanged(position, petrolList.size)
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