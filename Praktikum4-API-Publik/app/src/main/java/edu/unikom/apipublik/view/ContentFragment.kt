package edu.unikom.apipublik.view

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.View
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import edu.unikom.apipublik.R
import edu.unikom.apipublik.adapter.HeroAdapter
import edu.unikom.apipublik.viewModel.HeroViewModel

class ContentFragment : Fragment(R.layout.fragment_content) {

    private val viewModel: HeroViewModel by viewModels({ requireActivity() })
    private val adapter = HeroAdapter(mutableListOf())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.users.observe(viewLifecycleOwner) { user ->
            user?.powerstats?.let { stats ->
                val gson = Gson()
                val map: Map<String, Any?> = gson.fromJson(
                    gson.toJson(stats),
                    object : TypeToken<Map<String, Any?>>() {}.type
                )

                val statsList = map.toList()

                adapter.updateData(statsList)

                Log.d("ContentFragment", "Powerstats = $statsList")
            }
        }

        val recyclerView = (requireActivity() as MainActivity).getRecyclerView()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }
}