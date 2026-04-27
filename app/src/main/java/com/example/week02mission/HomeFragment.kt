package com.example.week02mission

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val dataStoreManager = DataStoreManager(requireContext())
        val heartButton = view.findViewById<ImageButton>(R.id.heartButton)

        var currentList: List<Product> = emptyList()

        // 데이터 가져오기
        lifecycleScope.launch {
            dataStoreManager.productListFlow.collect { list ->
                currentList = list
            }
        }

        // 하트 클릭
        heartButton.setOnClickListener {
            if (currentList.isNotEmpty()) {

                val product = currentList[0]

                val newList = currentList.map {
                    if (it.id == product.id) {
                        it.copy(isLiked = !it.isLiked)
                    } else it
                }

                lifecycleScope.launch {
                    dataStoreManager.saveProductList(newList)
                }
            }
        }

        return view
    }
}
