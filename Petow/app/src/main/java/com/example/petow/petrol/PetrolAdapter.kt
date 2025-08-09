package com.example.petow.petrol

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

class PetrolAdapter(
    private val context: Context,
    private val petrolList: ArrayList<PetrolDataOrderID>,
    private val sharedPreferences: SharedPreferences // Add SharedPreferences parameter
) : RecyclerView.Adapter<PetrolAdapter.PetrolViewHolder>() {

    lateinit var id:String
    class PetrolViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bookingId: TextView = itemView.findViewById(R.id.tvBookingId)
        val txnId: TextView = itemView.findViewById(R.id.tvTxnId)
        val dateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val amount: TextView = itemView.findViewById(R.id.tvAmount)
        val location: TextView = itemView.findViewById(R.id.tvLocation)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetrolViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_all_petrol, parent, false)
        return PetrolViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetrolViewHolder, position: Int) {
        val petrol = petrolList[position]
        holder.bookingId.text = petrol.orderId
        holder.txnId.text = petrol.paymentId ?: "N/A"
        holder.dateTime.text = petrol.dateTime
        holder.amount.text = petrol.totalAmount.toString()
        holder.location.text = petrol.locationName

        holder.itemView.setOnClickListener {
            showDetails(context, petrol)
        }
        holder.itemView.setOnLongClickListener {
            showDeleteConfirmationDialog(petrol.orderId, position)
            true
        }
    }

    override fun getItemCount(): Int {
        return petrolList.size
    }

    private fun showDetails(context: Context, petrol: PetrolDataOrderID) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_petrol_details, null)

        val dialog = AlertDialog.Builder(context)
            .setView(dialogView)
            .setTitle("Petrol Booking Details")
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .create()
        fun setText(viewId: Int, text: String?) {
            dialogView.findViewById<TextView>(viewId)?.text = text ?: "N/A"
        }

        setText(R.id.tvOrderIdPetrol, petrol.orderId)
        setText(R.id.tvVehicleTypePetrol, petrol.vehicleType)
        setText(R.id.tvVehicleNumberPetrol, petrol.vehicleNumber)
        setText(R.id.tvFuelTypePetrol, petrol.fuelType)
        setText(R.id.tvLiterPetrol, petrol.liter.toString())
        setText(R.id.tvDateTimePetrol, petrol.dateTime)
        setText(R.id.tvLatitudePetrol, petrol.latitude.toString())
        setText(R.id.tvLongitudePetrol, petrol.longitude.toString())
        setText(R.id.tvLocationPetrol, petrol.locationName)
        setText(R.id.tvPaymentIdPetrol, petrol.paymentId)
        setText(R.id.tvTotalAmountPetrol, petrol.totalAmount.toString())

        dialog.show()
    }

    private fun showDeleteConfirmationDialog(orderId: String, position: Int) {
        AlertDialog.Builder(context)
            .setTitle("Delete Confirmation")
            .setMessage("Are you sure you want to delete this booking?")
            .setPositiveButton("Delete") { _, _ ->
                deleteItemFromFirebase(orderId, position)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteItemFromFirebase(orderId: String, position: Int) {
        val id = sharedPreferences.getString("userId","")!!
        val databaseRef = FirebaseDatabase.getInstance().getReference("Petow/"+id+"/Petrol").child(orderId)
        databaseRef.removeValue().addOnSuccessListener {
            petrolList.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, petrolList.size)
            Toast.makeText(context, "Booking Deleted Successfully", Toast.LENGTH_SHORT).show()
        }.addOnFailureListener { exception ->
            Log.e("FirebaseDelete", "Failed to delete: ${exception.message}", exception)
            Toast.makeText(context, "Failed to Delete Booking", Toast.LENGTH_SHORT).show()
        }
    }
}
