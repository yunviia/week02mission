package com.example.week02mission

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class CartFragment : Fragment(R.layout.fragment_cart) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val orderButton = view.findViewById<Button>(R.id.btn_order)

        orderButton?.setOnClickListener {
            val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.main_bnv)
            bottomNav.selectedItemId = R.id.shop
        }
    }
}

