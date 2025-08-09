package com.example.fragmentsapplication

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var btn1 = findViewById<Button>(R.id.login)
        var btn2 = findViewById<Button>(R.id.signin)

        btn1.setOnClickListener({
            var fm = supportFragmentManager
            var tx = fm.beginTransaction()
            tx.replace(R.id.frame, BlankFragment())
            tx.commit()
        })

        btn2.setOnClickListener({
            var fm = supportFragmentManager
            var tx = fm.beginTransaction()
            tx.replace(R.id.frame, SignInFragment())
            tx.commit()
        })
    }
}