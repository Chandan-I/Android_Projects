package com.example.petow.admin

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AdminHistroyAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int {
        return 3
    }
    override fun createFragment(position: Int): Fragment {
        if (position==0)
            return PetrolAdminFragment()
        else if(position==1)
            return RepairAdminFragment()
        else
            return TowingAdminFragment()
    }
}

