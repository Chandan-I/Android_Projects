package com.example.checkboxapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.checkboxapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.cb1.setOnCheckedChangeListener({_, isChecked ->
            if(isChecked){
                Toast.makeText(this, "Selected "+binding.cb1.text, Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "Unselected "+binding.cb1.text, Toast.LENGTH_SHORT).show()
            }
        })
        binding.cb2.setOnCheckedChangeListener({_, isChecked ->
            if(isChecked){
                Toast.makeText(this, "Selected "+binding.cb2.text, Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "Unselected "+binding.cb2.text, Toast.LENGTH_SHORT).show()
            }
        })
        binding.cb3.setOnCheckedChangeListener({_, isChecked ->
            if(isChecked){
                Toast.makeText(this, "Selected "+binding.cb3.text, Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "Unselected "+binding.cb3.text, Toast.LENGTH_SHORT).show()
            }
        })
        binding.cb4.setOnCheckedChangeListener({_, isChecked ->
            if(isChecked){
                Toast.makeText(this, "Selected "+binding.cb4.text, Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "Unselected "+binding.cb4.text, Toast.LENGTH_SHORT).show()
            }
        })
        binding.cb5.setOnCheckedChangeListener({_, isChecked ->
            if(isChecked){
                Toast.makeText(this, "Selected "+binding.cb5.text, Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "Unselected "+binding.cb5.text, Toast.LENGTH_SHORT).show()
            }
        })
    }
}