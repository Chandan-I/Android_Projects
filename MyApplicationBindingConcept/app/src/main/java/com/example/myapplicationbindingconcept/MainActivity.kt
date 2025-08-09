package com.example.myapplicationbindingconcept

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplicationbindingconcept.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var bind = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bind.root)
        /*bind.button.setOnClickListener({
        var cal = Calendar.getInstance()
        var year =  cal.get(Calendar.YEAR)
        var month = cal.get(Calendar.MONTH)
        var day = cal.get(Calendar.DATE)
        var dp = DatePickerDialog(this, {_,sy,sm,sd ->
                bind.t1.setText("Selected date is: "+sd+"/"+sm+1+"/"+sd)
            },year,month,day)
        dp.show()
        })*/
        var customview = layoutInflater.inflate(R.layout.custom_dailog,null)
        bind.button2.setOnClickListener({
        var dailog = AlertDialog.Builder(this).setView(customview)
            .setCancelable(false)
            .setPositiveButton("Submit"){ dailog, _ ->
                        var eview = customview.findViewById<EditText>(R.id.et1)
                            Toast.makeText(this,"Welcome "+eview.getText().toString(), Toast.LENGTH_LONG).show()
                            dailog.dismiss()
                        }
            .setNegativeButton("Cancel"){ dailog, _ ->
                var tview = customview.findViewById<TextView>(R.id.t1)
                Toast.makeText(this,"Invalid", Toast.LENGTH_LONG).show()
                dailog.dismiss()
            }
            dailog.show()
        })

    }
}