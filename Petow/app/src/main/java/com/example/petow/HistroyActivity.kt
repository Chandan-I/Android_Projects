package com.example.petow
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class HistroyActivity : AppCompatActivity() {
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_histroy)

        var viewPager = findViewById<ViewPager2>(R.id.viewPager)
        var tabLayout=findViewById<TabLayout>(R.id.tab)
        val adapter: HistroyAdapter = HistroyAdapter(this)
        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout,viewPager, { tab, position ->
            if (position==0)
                tab.setText("Petrol History")
            else if (position==1)
                tab.setText("repair History")
            else
                tab.setText("Towing History")
        }).attach()
    }
}
