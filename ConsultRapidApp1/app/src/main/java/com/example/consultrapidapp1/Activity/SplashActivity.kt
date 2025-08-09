package com.example.consultrapidapp1.Activity

import android.content.Intent
import android.os.Bundle
import com.example.consultrapidapp1.Authentication.LoginActivity
import com.example.consultrapidapp1.Authentication.RegistrationActivity
import com.example.consultrapidapp1.Doctor.DoctorLogin
import com.example.consultrapidapp1.databinding.ActivitySplashBinding

class SplashActivity : BaseActivity() {
    private lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            startBtn.setOnClickListener{
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
            }

        }

        binding.apply {
            doctorButton.setOnClickListener{
                startActivity(Intent(this@SplashActivity, DoctorLogin::class.java))
            }
        }

    }
}