package com.example.seekbarapplication

import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

//        Image Slider

        val pager = findViewById<ViewPager2>(R.id.viewPager)
        val images = listOf(
            R.drawable.captain_america,
            R.drawable.dr_strange,
            R.drawable.ironman,
            R.drawable.avengers
        )
        val adapter = MyImageAdapter(images)
        pager.adapter = adapter
        pager.orientation = ViewPager2.ORIENTATION_HORIZONTAL





        /*
        var seek = findViewById<SeekBar>(R.id.seek)
        var seekvalue = findViewById<TextView>(R.id.seekvalue)

       // seek.incrementProgressBy(5) ---> increase by the value
        seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                p0: SeekBar?,
                p1: Int,
                p2: Boolean
            ) {
                seekvalue.setText("Progress is :"+p1)
            }

            override fun onStartTrackingTouch(p0: SeekBar?) {

            }

            override fun onStopTrackingTouch(p0: SeekBar?) {

            }

        })
*/

    }
}