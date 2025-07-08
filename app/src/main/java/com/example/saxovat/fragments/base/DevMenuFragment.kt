package com.example.saxovat.fragments.base

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.cardview.widget.CardView
import com.example.saxovat.R

class DevMenuFragment : Fragment() {
    lateinit var view_: View
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val fragment = Developers()

        view_ = inflater.inflate(R.layout.fragment_dev_menu, container, false)

        view_.findViewById<CardView>(R.id.nosirbek_item).setOnClickListener {
            val bunde = Bundle().apply {
                putString("name","Yusupov Nosirbek")
                putString("data", "")
                putInt("img", 1)
                putInt("skill",1)
            }
            fragment.arguments = bunde
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.developers_layout, fragment)
                .addToBackStack(null)
                .commit()
        }

        view_.findViewById<CardView>(R.id.asadbek_item).setOnClickListener {

            val bunde = Bundle().apply {
                putString("name","Masharipov Asadbek")
                putString("data", "")
                putInt("img", 2)
                putInt("skill",2)
            }
            fragment.arguments = bunde
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.developers_layout, fragment)
                .addToBackStack(null)
                .commit()

        }
        return view_
    }
}