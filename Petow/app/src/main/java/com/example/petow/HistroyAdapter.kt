package com.example.petow

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.petow.petrol.PetrolFragment
import com.example.petow.repair.PunctureFragment
import com.example.petow.towing.TowingFragment

class HistroyAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity)
{
    override fun getItemCount(): Int {
        return 3
    }
    override fun createFragment(position: Int): Fragment {
        if (position==0)
            return PetrolFragment()
        else if(position==1)
            return PunctureFragment()
        else
            return TowingFragment()
    }
}

