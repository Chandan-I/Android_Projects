package com.example.consultrapidapp1.Activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.example.consultrapidapp1.Model.DoctorsModel
import com.example.consultrapidapp1.R
import com.example.consultrapidapp1.databinding.ActivityDetailBinding

class DetailActivity : BaseActivity() {
    private lateinit var binding: ActivityDetailBinding
    private var item: DoctorsModel? = null  // Null safety

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getBundle()
    }

    private fun getBundle() {
        item = intent.getParcelableExtra("object")

        if (item == null) {
            finish()  // Close activity if data is missing
            return
        }

        binding.apply {
            specialTxt.text = item!!.doctorSpecialization
            titleTxt.text = "${item!!.doctorFirstName} ${item!!.doctorLastName}"
            experiensTxt.text = "${item!!.doctorExperience} Years"
            doctorBioTxt.text = item!!.bioTxt

            backBtn.setOnClickListener { finish() }

            makeBtn.setOnClickListener {
                val intent = Intent(this@DetailActivity, AppointmentActivity::class.java).apply {
                    putExtra("doctorPhone", item!!.doctorPhone)
                    putExtra("doctorName", "${item!!.doctorFirstName} ${item!!.doctorLastName}")

                    // Replace with actual patient session data
                    putExtra("patientName", "Chandu Raj")
                    putExtra("patientPhone", "9572600598")
                }
                ContextCompat.startActivity(this@DetailActivity, intent, null)
            }

            messageBtn.setOnClickListener {
                val uri = Uri.parse("smsto:${item!!.doctorPhone}")
                val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
                    putExtra("sms_body", "Hello Doctor, I would like to book an appointment.")
                }
                startActivity(intent)
            }

            callBtn.setOnClickListener {
                val uri = "tel:${item!!.doctorPhone.trim()}"
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse(uri))  // Changed ACTION_CALL to ACTION_DIAL for security
                startActivity(intent)
            }

            shareBtn.setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, item!!.doctorFirstName)
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "Dr. ${item!!.doctorFirstName} ${item!!.doctorLastName}\nContact: ${item!!.doctorPhone}"
                    )
                }
                startActivity(Intent.createChooser(intent, "Share via"))
            }

            Glide.with(this@DetailActivity)
                .load(R.drawable.default_doctor_icon)
                .into(img)
        }
    }
}
