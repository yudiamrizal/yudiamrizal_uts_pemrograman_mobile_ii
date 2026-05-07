package id.ac.polbeng.yudiamrizal.fakerapi.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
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

    private var _binding: FragmentPersonBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: UserAdapter

    // Simpan semua data user
    private var allUsers: List<UserItem> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentPersonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFilterButton()
        setupSwipeRefresh()

        getUsers()
    }

    // =========================
    // RecyclerView
    // =========================

    private fun setupRecyclerView() {

        adapter = UserAdapter()

        binding.rvUser.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvUser.adapter = adapter

        adapter.setOnItemClickCallback(
            object : UserAdapter.OnItemClickCallback {

                override fun onItemClicked(data: UserItem) {

                    val intent =
                        Intent(requireContext(), DetailUser::class.java)

                    val json = Gson().toJson(data)

                    intent.putExtra(Config.EXTRA_USER, json)

                    startActivity(intent)
                }
            }
        )
    }

    // =========================
    // Filter Button
    // =========================

    private fun setupFilterButton() {

        // Default pilih Male
        binding.toggleGender.check(binding.btnMale.id)

        binding.toggleGender.addOnButtonCheckedListener {

                _, checkedId, isChecked ->

            if (isChecked) {

                when (checkedId) {

                    binding.btnMale.id -> {
                        filterUsers("male")
                    }

                    binding.btnFemale.id -> {
                        filterUsers("female")
                    }
                }
            }
        }
    }

    // =========================
    // Swipe Refresh
    // =========================

    private fun setupSwipeRefresh() {

        binding.swipeRefresh.setOnRefreshListener {
            getUsers()
        }
    }

    // =========================
    // Request API
    // =========================

    private fun getUsers() {

        binding.progressBar.visibility = View.VISIBLE

        val client = ApiConfig.getApiService().getUsers()

        client.enqueue(object : Callback<UserResponse> {

            override fun onResponse(
                call: Call<UserResponse>,
                response: Response<UserResponse>
            ) {

                binding.progressBar.visibility = View.GONE
                binding.swipeRefresh.isRefreshing = false

                if (response.isSuccessful) {

                    response.body()?.data?.let {

                        setData(it)
                    }
                }
            }

            override fun onFailure(
                call: Call<UserResponse>,
                t: Throwable
            ) {

                binding.progressBar.visibility = View.GONE
                binding.swipeRefresh.isRefreshing = false

                Toast.makeText(
                    requireContext(),
                    "Gagal mengambil data",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    // =========================
    // Simpan Data API
    // =========================

    private fun setData(users: List<UserItem>) {

        allUsers = users

        // Default tampil Male
        filterUsers("male")
    }

    // =========================
    // Filter Gender
    // =========================

    private fun filterUsers(gender: String) {

        val filteredList = allUsers.filter {

            it.gender.lowercase() == gender
        }

        adapter.submitList(filteredList)
    }

    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }
}