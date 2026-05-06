package com.example.week02mission

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.week02mission.databinding.FragmentHomeBinding
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch


class HomeFragment : Fragment() {

    private lateinit var dataStoreManager: DataStoreManager

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dataStoreManager = DataStoreManager(requireContext())


        val itemList = listOf(
            Item(
                image = R.drawable.item1,
                name = "Air Jordan",
                explain = "White",
                color = "White",
                price = "US $185"
            ),
            Item(
                image = R.drawable.item2,
                name = "Socks",
                explain = "Black",
                color = "Black",
                price = "US $10"
            ),
            Item(
                image = R.drawable.item3,
                name = "Nike Air Force",
                explain = "White",
                color = "White",
                price = "US $115"
            ),
            Item(
                image = R.drawable.item4,
                name = "Jordan Essentials",
                explain = "Gray",
                color = "Gray",
                price = "US $120"
            )
        )


        val homeAdapter = ItemHomeAdapter { clickedItem ->
            lifecycleScope.launch {
                val currentList = dataStoreManager.getItems().toMutableList()
                currentList.add(clickedItem)
                dataStoreManager.saveItems(currentList)
            }
        }

        binding.recyclerView.apply {
            adapter = homeAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }

        lifecycleScope.launch {
            val savedList = dataStoreManager.getItems()

            if (savedList.isEmpty()) {
                dataStoreManager.saveItems(itemList)
                homeAdapter.submitList(itemList)
            } else {
                homeAdapter.submitList(savedList)
            }
        }

    }
}