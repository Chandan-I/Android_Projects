package com.example.tabfragmentapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var viewPager = findViewById<ViewPager2>(R.id.viewPager)
        var tablayout = findViewById<TabLayout>(R.id.tab)

        val adapter: FragmentViewPagerAdapter = FragmentViewPagerAdapter(this)

        viewPager.adapter = adapter

        TabLayoutMediator(tablayout, viewPager, TabLayoutMediator.TabConfigurationStrategy({tab, position ->
            if (position == 0)
                tab.setText("Login")
            else
                tab.setText("SignIn")
        })).attach()
    }
}