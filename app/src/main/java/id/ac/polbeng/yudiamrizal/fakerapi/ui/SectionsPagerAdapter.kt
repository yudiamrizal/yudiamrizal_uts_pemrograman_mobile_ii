package id.ac.polbeng.yudiamrizal.fakerapi.ui

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import id.ac.polbeng.yudiamrizal.fakerapi.ui.PersonFragment
import id.ac.polbeng.yudiamrizal.fakerapi.ui.ProfileFragment

class SectionsPagerAdapter(activity: AppCompatActivity) :
    FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PersonFragment()
            1 -> ProfileFragment()
            else -> PersonFragment()
        }
    }
}