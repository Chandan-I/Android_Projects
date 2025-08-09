package com.example.cardviewapplication

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var btnobj = findViewById<Button>(R.id.btn1)
        var ename = findViewById<EditText>(R.id.edt1)
        var epass = findViewById<EditText>(R.id.ep1)

        btnobj.setOnClickListener({
            var name = ename.text.toString()
            var pass = epass.text.toString()
            if(name == "raj" && pass == "chandu"){
                var layoutobj = LayoutInflater.from(this)
                var viewobj = layoutobj.inflate(R.layout.custom_toast,null)
                var tv = viewobj.findViewById<TextView>(R.id.textView)
                tv.setText("Welcome " +name)
                var customtoast  = Toast(this)
                customtoast.view = viewobj
                customtoast.duration = Toast.LENGTH_LONG
                customtoast.show()
            }
            else{
                Toast.makeText(this,"Invalid Credentials", Toast.LENGTH_LONG).show()
            }
        })
    }
}