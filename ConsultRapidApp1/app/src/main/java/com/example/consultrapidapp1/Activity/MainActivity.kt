package com.example.consultrapidapp1.Activity
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultrapidapp1.Adapter.NearDoctorsAdapter
import com.example.consultrapidapp1.ViewModel.MainViewModel
import com.example.consultrapidapp1.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPreferences: SharedPreferences
    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sharedPreferences = getSharedPreferences("PatientPrefs", Context.MODE_PRIVATE)
        updatePatientName()
        initNearByDoctor()
    }

    private fun updatePatientName() {
        val patientName = sharedPreferences.getString("patientName", "User")
        binding.textView3.text = "Hi, $patientName"
    }

    private fun initNearByDoctor() {
        binding.apply {
            progressBar2.visibility = View.VISIBLE
            viewModel.loadDoctors().observe(this@MainActivity, Observer {
                topView.layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.VERTICAL, false)
                topView.adapter = NearDoctorsAdapter(it)
                progressBar2.visibility = View.GONE
            })
        }
    }
}
