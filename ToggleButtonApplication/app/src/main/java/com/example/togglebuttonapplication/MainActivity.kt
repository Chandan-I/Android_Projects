package com.example.togglebuttonapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.togglebuttonapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var bind = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bind.root)
        bind.tb.setOnCheckedChangeListener{_, isChecked ->
            if(isChecked){
                bind.t1.text = "Toggle is On"
            }
            else{
                bind.t1.text = "Toggle is Off"
            }
        }
    }
}