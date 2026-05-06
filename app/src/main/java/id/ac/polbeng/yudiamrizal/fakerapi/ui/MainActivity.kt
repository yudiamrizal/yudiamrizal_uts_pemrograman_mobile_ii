package id.ac.polbeng.yudiamrizal.fakerapi.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.DividerItemDecoration
import com.google.gson.Gson
import id.ac.polbeng.yudiamrizal.fakerapi.adapter.UserAdapter
import id.ac.polbeng.yudiamrizal.fakerapi.databinding.ActivityMainBinding
import id.ac.polbeng.yudiamrizal.fakerapi.helpers.Config
import id.ac.polbeng.yudiamrizal.fakerapi.model.UserItem
import id.ac.polbeng.yudiamrizal.fakerapi.response.UserResponse
import id.ac.polbeng.yudiamrizal.fakerapi.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.google.android.material.tabs.TabLayoutMediator
import id.ac.polbeng.yudiamrizal.fakerapi.ui.SectionsPagerAdapter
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
                else -> ""
            }
        }.attach()
    }
}