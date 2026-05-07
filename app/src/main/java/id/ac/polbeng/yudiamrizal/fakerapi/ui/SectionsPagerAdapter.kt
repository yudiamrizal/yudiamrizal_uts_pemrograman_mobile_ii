package id.ac.polbeng.yudiamrizal.fakerapi.ui

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class SectionsPagerAdapter(activity: AppCompatActivity) :
    FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PersonFragment()
            1 -> ProfileFragment()
            2 -> InfoAplikasiFragment()
            else -> PersonFragment()
        }
    }
}