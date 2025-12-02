package com.example.mycourse

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

//kelas yang digunakan untuk mengatur antara tab layout dan viewpager
class SectionPagerAdapter(activity: AppCompatActivity):
    FragmentStateAdapter (activity) {

        //fungsi yang menentukan tab mana merujuk ke tab mana
    override fun createFragment(position: Int): Fragment {
        var fragment: Fragment? = null
            when(position) {
                0 -> fragment = MateriSatuFragment()
                1 -> fragment = MateriDuaFragment()
        }
        return fragment as Fragment
    }

    override fun getItemCount(): Int {
        //karena punya 2 tabs maka return 2
        return 2
    }

}