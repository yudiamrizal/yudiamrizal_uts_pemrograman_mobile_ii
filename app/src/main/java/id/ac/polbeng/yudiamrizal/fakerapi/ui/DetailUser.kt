package id.ac.polbeng.yudiamrizal.fakerapi.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.gson.Gson
import id.ac.polbeng.yudiamrizal.fakerapi.databinding.ActivityDetailUserBinding
import id.ac.polbeng.yudiamrizal.fakerapi.helpers.Config
import id.ac.polbeng.yudiamrizal.fakerapi.model.UserItem

class DetailUser : AppCompatActivity() {

    private lateinit var binding: ActivityDetailUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent
        val json = intent.getStringExtra(Config.EXTRA_USER)

        val user = Gson().fromJson(json, UserItem::class.java)

        // Set data ke view
        binding.tvName.text = "${user.firstname} ${user.lastname}"
        binding.tvEmail.text = user.email
        binding.tvPhone.text = user.phone
        binding.tvGender.text = user.gender
        binding.tvBirthday.text = user.birthday
        binding.tvCity.text = user.address.city
        binding.tvCountry.text = user.address.country
        binding.tvWebsite.text = user.website
        binding.tvId.text = user.id.toString()
        binding.tvStreet.text = user.address.street
        binding.tvZipcode.text = user.address.zipcode

        Glide.with(this)
            .load(user.image)
            .into(binding.imgUser)
    }
}