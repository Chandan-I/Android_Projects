package com.example.consultrapidapp1.Doctor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.consultrapidapp1.R

class AppointmentAdapter(private val appointmentList: List<Appointment>) :
    RecyclerView.Adapter<AppointmentAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val patientName: TextView = view.findViewById(R.id.patientNameTxt)
        val appointmentDate: TextView = view.findViewById(R.id.dateTxt)
        val appointmentTime: TextView = view.findViewById(R.id.timeTxt)
        val transactionID: TextView = view.findViewById(R.id.transactionTxt)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_appointment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val appointment = appointmentList[position]
        holder.patientName.text = "Patient: ${appointment.patientName}"
        holder.appointmentDate.text = "Date: ${appointment.date}"
        holder.appointmentTime.text = "Time: ${appointment.time}"
        holder.transactionID.text = "Transaction: ${appointment.transactionID}"
    }

    override fun getItemCount() = appointmentList.size
}
