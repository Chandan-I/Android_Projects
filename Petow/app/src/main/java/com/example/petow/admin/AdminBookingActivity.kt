package com.example.petow.admin

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.petow.HistroyAdapter
import com.example.petow.LoginActivity
import com.example.petow.R
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class AdminBookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_admin_booking)


        var viewPager = findViewById<ViewPager2>(R.id.viewPagerAdmin);
        var tabLayout=findViewById<TabLayout>(R.id.tabAdmin);
        val adapter: AdminHistroyAdapter = AdminHistroyAdapter(this)
        viewPager.adapter = adapter

        Handler(Looper.getMainLooper()).postDelayed({
        startActivity(Intent(this@AdminBookingActivity,LoginActivity::class.java))
         Toast.makeText(this@AdminBookingActivity,"ReLogin as Per security reason",Toast.LENGTH_LONG).show()
        },600000)

        TabLayoutMediator(tabLayout,viewPager, { tab, position ->
            if (position==0)
                tab.setText("Petrol History")
            else if (position==1)
                tab.setText("Repair History")
            else
                tab.setText("Towing History")
        }).attach()


    }
}