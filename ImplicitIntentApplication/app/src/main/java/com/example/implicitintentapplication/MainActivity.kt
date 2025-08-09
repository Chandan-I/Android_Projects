package com.example.implicitintentapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val edit = findViewById<EditText>(R.id.e1)
        val button = findViewById<Button>(R.id.btn)

        button.setOnClickListener({

            var intent = Intent(Intent.ACTION_SEND)
            intent.setType("message/efc822")
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("chandu123@gmail.com", "raj123@gmail.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Please Solve My Query")
            intent.putExtra(Intent.EXTRA_TEXT, edit.text.toString())
            startActivity(intent)
        })
    }
}