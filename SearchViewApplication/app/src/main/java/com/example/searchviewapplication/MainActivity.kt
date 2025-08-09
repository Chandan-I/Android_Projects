package com.example.searchviewapplication

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var data = listOf("Apple", "Animal", "Ape", "Aggregation", "App", "Admin", "Allow")

        var search = findViewById<SearchView>(R.id.searchview)
        var text = findViewById<TextView>(R.id.result)

        search.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()){
                    text.text = "Type Something"
                }
                else{
                    var matchData =  data.filter { it.contains(newText, ignoreCase = true) }

                    if(matchData.isNotEmpty()){
                        text.text = matchData.joinToString("\n")
                    }
                    else{
                        text.text = "No Item Found"
                    }
                }
                return true
            }

        })

    }
}