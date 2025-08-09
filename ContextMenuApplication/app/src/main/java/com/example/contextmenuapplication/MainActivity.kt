package com.example.contextmenuapplication

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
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
        val textview = findViewById<TextView>(R.id.context_menu_target)
        registerForContextMenu(textview)

        val button = findViewById<Button>(R.id.btn)
        button.setOnClickListener {
            showPopupMenu(it)//in place of 'it' we can also use it's name i.e 'button'
        }
    }
    override fun onCreateContextMenu(menu: ContextMenu?, v: View, menuInfo: ContextMenu.ContextMenuInfo?){
        super.onCreateContextMenu(menu,v,menuInfo)
        menuInflater.inflate(R.menu.context_menu_option, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.i1 -> Toast.makeText(this, "Call",Toast.LENGTH_SHORT).show()
            R.id.i2 -> Toast.makeText(this, "Message",Toast.LENGTH_SHORT).show()
            R.id.i3 -> Toast.makeText(this, "Delete",Toast.LENGTH_SHORT).show()
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showPopupMenu(view: android.view.View) {
        val popup = PopupMenu(this, view)
        val inflater: MenuInflater = popup.menuInflater
        inflater.inflate(R.menu.context_menu_option, popup.menu)
        popup.setOnMenuItemClickListener { menuItem: MenuItem ->

            when (menuItem.itemId) {
                R.id.i1 -> Toast.makeText(this, "Call", Toast.LENGTH_SHORT).show()
                R.id.i2 -> Toast.makeText(this, "Message", Toast.LENGTH_SHORT).show()
                R.id.i3 -> Toast.makeText(this, "Delete", Toast.LENGTH_SHORT).show()
            }
            true
        }
        popup.show()
    }
}
