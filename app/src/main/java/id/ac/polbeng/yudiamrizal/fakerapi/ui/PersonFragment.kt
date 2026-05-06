package id.ac.polbeng.yudiamrizal.fakerapi.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import id.ac.polbeng.yudiamrizal.fakerapi.adapter.UserAdapter
import id.ac.polbeng.yudiamrizal.fakerapi.databinding.FragmentPersonBinding
import id.ac.polbeng.yudiamrizal.fakerapi.helpers.Config
import id.ac.polbeng.yudiamrizal.fakerapi.model.UserItem
import id.ac.polbeng.yudiamrizal.fakerapi.response.UserResponse
import id.ac.polbeng.yudiamrizal.fakerapi.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PersonFragment : Fragment() {

    private lateinit var binding: FragmentPersonBinding
    private lateinit var adapter: UserAdapter   // ✅ adapter jadi global

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPersonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val layoutManager = LinearLayoutManager(requireContext())
        binding.rvUser.layoutManager = layoutManager

        // ✅ inisialisasi adapter sekali saja
        adapter = UserAdapter()
        binding.rvUser.adapter = adapter

        // ✅ set click listener sekali saja
        adapter.setOnItemClickCallback(object : UserAdapter.OnItemClickCallback {
            override fun onItemClicked(data: UserItem) {
                val intent = Intent(requireContext(), DetailUser::class.java)
                val json = Gson().toJson(data)
                intent.putExtra(Config.EXTRA_USER, json)
                startActivity(intent)
            }
        })

        getUsers()
    }

    private fun getUsers() {
        // tampilkan loading (opsional kalau ada progressBar)
        binding.progressBar.visibility = View.VISIBLE

        val client = ApiConfig.getApiService().getUsers()

        client.enqueue(object : Callback<UserResponse> {
            override fun onResponse(
                call: Call<UserResponse>,
                response: Response<UserResponse>
            ) {
                binding.progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    response.body()?.data?.let {
                        setData(it)
                    }
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                binding.progressBar.visibility = View.GONE
            }
        })
    }

    private fun setData(users: List<UserItem>) {
        // ✅ hanya update data, tidak buat adapter baru
        adapter.submitList(users)
    }
}