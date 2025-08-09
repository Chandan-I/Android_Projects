package com.example.consultrapidapp1.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.consultrapidapp1.Activity.DetailActivity
import com.example.consultrapidapp1.Model.DoctorsModel
import com.example.consultrapidapp1.R
import com.example.consultrapidapp1.databinding.ViewholderNearbyDoctorBinding

class NearDoctorsAdapter(val items: MutableList<DoctorsModel>) : RecyclerView.Adapter<NearDoctorsAdapter.Viewholder>() {
    private var context: Context? = null

    class Viewholder(val binding: ViewholderNearbyDoctorBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NearDoctorsAdapter.Viewholder {
        context = parent.context
        return Viewholder(
            ViewholderNearbyDoctorBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: NearDoctorsAdapter.Viewholder, position: Int) {
        val doctor = items[position]
        holder.binding.nameTxt.text = doctor.doctorFirstName
        holder.binding.specialTxt.text = doctor.doctorSpecialization
        holder.binding.costTxt.text = doctor.doctorFee

        // Load doctor image if available, otherwise use default icon
        Glide.with(holder.itemView.context)
            .load(R.drawable.default_doctor_icon) // Replace with actual drawable resource
            .into(holder.binding.img)

        holder.binding.root.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("object", doctor)
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = items.size
}
