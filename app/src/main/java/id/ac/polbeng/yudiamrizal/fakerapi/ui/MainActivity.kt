package id.ac.polbeng.yudiamrizal.fakerapi.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.yudiamrizal.fakerapi.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = SectionsPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, pos ->
            tab.text = when (pos) {
                0 -> "Daftar Person"
                1 -> "Profil Developer"
                2 -> "Info"
                else -> ""
            }
        }.attach()
    }
}