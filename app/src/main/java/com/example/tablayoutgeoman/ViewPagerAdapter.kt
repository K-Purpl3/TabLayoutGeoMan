package com.example.tablayoutgeoman

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int {
        return 3
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> MyFragment.newInstance("Fragment 1")
            1 -> MyFragment.newInstance("Fragment 2")
            2 -> MyFragment.newInstance("Fragment 3")
            else -> MyFragment.newInstance("Fragment 1")
        }
    }
}
