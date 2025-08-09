package com.example.tabfragmentapplication

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class FragmentViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity){
    override fun createFragment(position: Int): Fragment {
        if (position==0){
            return LoginFragment();
        }
        else{
            return SignInFragment()
        }
    }

    override fun getItemCount(): Int {
        return 2
    }

}