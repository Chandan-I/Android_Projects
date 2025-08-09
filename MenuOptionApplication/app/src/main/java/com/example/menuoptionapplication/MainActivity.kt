package com.example.menuoptionapplication

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.i1 -> Toast.makeText(this, "Home",Toast.LENGTH_SHORT).show()
            R.id.i2 -> Toast.makeText(this, "Profile",Toast.LENGTH_SHORT).show()
            R.id.i3 -> Toast.makeText(this, "Setting",Toast.LENGTH_SHORT).show()
            R.id.i4 -> Toast.makeText(this, "Logout",Toast.LENGTH_SHORT).show()
        }
        return super.onOptionsItemSelected(item)
    }
}