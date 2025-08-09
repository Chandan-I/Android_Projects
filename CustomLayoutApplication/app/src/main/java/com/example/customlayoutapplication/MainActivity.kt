package com.example.customlayoutapplication

import android.app.LauncherActivity
import android.graphics.pdf.models.ListItem
import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var list = findViewById<ListView>(R.id.list_view)
        var obj1 = ListItem(R.drawable.logo, "Trial", "Image")
        var obj2 = ListItem(R.drawable.logo, "My App", "Only for learner")
        var data = listOf(obj1, obj2)

        var my = CustomAdapter(this, data)
        list.adapter = my
    }
}