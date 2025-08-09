package com.example.listviewspinnerautocompleteapplication

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.listviewspinnerautocompleteapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var list = binding.l1
        
        var data = arrayOf("App","Battery","Storage")
        var adptr = ArrayAdapter(this,android.R.layout.simple_list_item_1, data)
        list.adapter = adptr

        list.setOnItemClickListener{parent, view, position, id ->
            Toast.makeText(this,"You clicked "+data[position],Toast.LENGTH_LONG).show()

        }


        var spinner = binding.spin
        var data1 = arrayOf("India","Japan","Sri Lanka","America","Jamaica")
        var adptr1 = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item, data1)
        spinner.adapter = adptr1

       /* spinner.setOnItemClickListener{parent, view, position, id ->
            var choice = data1[position]
            Toast.makeText(this,"Clicked Country is "+data1[position],Toast.LENGTH_LONG).show()
        }
        App Crash ho raha hai*/

        spinner.onItemSelectedListener = object:AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                var choice = data1[p2]
                Toast.makeText(applicationContext ,"Clicked Country is "+choice,Toast.LENGTH_LONG).show()
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }


        }
    }
}