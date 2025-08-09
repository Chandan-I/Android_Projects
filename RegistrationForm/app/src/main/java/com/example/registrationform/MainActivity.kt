package com.example.registrationform

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val b = findViewById<Button>(R.id.btn)
        val fn = findViewById<EditText>(R.id.e1)
        val ln = findViewById<EditText>(R.id.e2)
        val pass = findViewById<EditText>(R.id.p1)
        val confpass = findViewById<EditText>(R.id.p2)

        b.setOnClickListener {
            val first = fn.text.toString()
            val last = ln.text.toString()
            val password = pass.text.toString()
            val confirmPassword = confpass.text.toString()

            if (password == confirmPassword) {
                Toast.makeText(this, "Welcome $first $last", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Password Mismatch", Toast.LENGTH_LONG).show()
            }
        }

        val loginPage = findViewById<LinearLayout>(R.id.login)
        loginPage.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() //to remove activity from activity stack.
        }
    }
}
