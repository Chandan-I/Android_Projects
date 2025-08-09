package com.example.bmiapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bmiapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btn.setOnClickListener {
            val height = binding.ht.text.toString()
            val weight = binding.wt.text.toString()

            val ht = height.toFloatOrNull()
            val wt = weight.toFloatOrNull()

            if (ht == null || wt == null) {
                binding.rt.setText("Please enter valid numeric values for height and weight")
                binding.rt1.setText("0")
            } else if (ht <= 0 || wt <= 0) {
                binding.rt.setText("Height/Weight must be greater than zero")
                binding.rt1.setText("0")
            } else {

                val htInMeters = ht / 100
                val bmi = wt / (htInMeters * htInMeters)

                binding.rt.setText("Your BMI is %.2f".format(bmi))
                when {
                    bmi < 18.5 -> binding.rt1.setText("You are Underweight")
                    bmi in 18.5..24.9 -> binding.rt1.setText("You are Healthy")
                    bmi in 25.0..29.9 -> binding.rt1.setText("You are Overweight")
                    else -> binding.rt1.setText("You are Obese")
                }
            }
        }
    }
}
