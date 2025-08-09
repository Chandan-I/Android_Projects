package com.example.registrationform

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        val signup_page = findViewById<LinearLayout>(R.id.signup)
        signup_page.setOnClickListener({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        })
        var email = findViewById<EditText>(R.id.email)
        var pass = findViewById<EditText>(R.id.pass)
        var b = findViewById<Button>(R.id.btn)
        b.setOnClickListener({
            val mail = email.text.toString()
            val pas = pass.text.toString()
            if(mail != "" && pas != ""){
                Toast.makeText(this,"You are Logged in!", Toast.LENGTH_LONG).show()
            }else if (mail == ""){
                Toast.makeText(this,"Enter email!", Toast.LENGTH_LONG).show()
            }else{
                Toast.makeText(this,"Enter Password!", Toast.LENGTH_LONG).show()
            }
        })
    }
}