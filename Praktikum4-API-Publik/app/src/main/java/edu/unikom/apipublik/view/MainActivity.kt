package edu.unikom.apipublik.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import dagger.hilt.android.AndroidEntryPoint
import edu.unikom.apipublik.databinding.ActivityMainBinding
import edu.unikom.apipublik.viewModel.HeroViewModel
import com.bumptech.glide.Glide
import edu.unikom.apipublik.R

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: HeroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.fetchUsers()

        viewModel.users.observe(this) { userList ->
            userList?.let {
                binding.itemName.text = userList.name
                binding.itemBiography.text = userList.biography?.fullName


                Glide.with(this)
                    .load(userList.images?.url)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(binding.itemAvatar)
            }
        }

        if (savedInstanceState == null) {
            loadFragment(ContentFragment())
        }
    }

    fun getRecyclerView() = binding.recyclerContent

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}