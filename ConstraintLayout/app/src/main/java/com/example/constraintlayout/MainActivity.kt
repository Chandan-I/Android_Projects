package com.example.constraintlayout

import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d("Lifecycle", "onCreate method is running")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val b = findViewById<Button>(R.id.btn1)
        b.setOnClickListener({
            b.setText("Welcome")
            Toast.makeText(this, "login Successfully", Toast.LENGTH_LONG).show()
            //We use .show() because .makeText() gives us an Object in return.
            // If we want to use that object multiple times then we must write
            // var obj = Toast.makeText(this, "login Successfully", Toast.LENGTH_LONG)
            // and then obj.show()
          /*  var toast = Toast.makeText(this, "login Successfully", Toast.LENGTH_LONG)
            toast.setGravity(Gravity.TOP or Gravity.CENTER_HORIZONTAL,0,0)
            toast.show()    (This is customised toast)*/
        })

        val b2 = findViewById<Button>(R.id.btn2)
        b2.setOnClickListener({
           var tst = Toast.makeText(this, "hello this is custom toast", Toast.LENGTH_LONG)

            var layoutObj = LayoutInflater.from(this)
            var viewobj = layoutObj.inflate(R.layout.custom_toast,null)

            var customtoast = Toast(this)
            customtoast.view = viewobj
            customtoast.duration = Toast.LENGTH_LONG
            customtoast.setGravity(Gravity.TOP or Gravity.CENTER_HORIZONTAL,0,0)
            customtoast.show()
        })
    }
/*    override fun onStart() {
        super.onStart()
        Log.d("Lifecycle", "onStart method is running")
    }
    override fun onResume() {
        super.onResume()
        Log.d("Lifecycle", "onResume method is running")
    }
    override fun onPause() {
        super.onPause()
        Log.d("Lifecycle", "onPause method is running")
    }
    override fun onRestart() {
        super.onRestart()
        Log.d("Lifecycle", "onRestart method is running")
    }
    override fun onStop() {
        super.onStop()
        Log.d("Lifecycle", "onStop method is running")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lifecycle", "onDestroy method is running")
    }*/


}