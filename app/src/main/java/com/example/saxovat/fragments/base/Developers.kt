package com.example.saxovat.fragments.base

import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.saxovat.R

class Developers : Fragment() {
    lateinit var view_: View

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        view_ = inflater.inflate(R.layout.fragment_developers, container, false)

        var name_ = arguments?.getString("name")
        var data_ = arguments?.getString("data")
        var img_ = arguments?.getInt("img")

        if (img_ == 1){
            view_.findViewById<ImageView>(R.id.dev_img).setImageResource(R.drawable.nosirbek_img)
            view_.findViewById<TextView>(R.id.dev_name).text = name_.toString()
            view_.findViewById<TextView>(R.id.dev_data).text = data_.toString()
            view_.findViewById<ImageView>(R.id.dev_skill).setImageResource(R.drawable.nosirbek_dtm)
        }else if (img_ == 2){
            view_.findViewById<ImageView>(R.id.dev_img).setImageResource(R.drawable.asadbek_img)
            view_.findViewById<TextView>(R.id.dev_name).text = name_.toString()
            view_.findViewById<TextView>(R.id.dev_data).text = data_.toString()
            view_.findViewById<ImageView>(R.id.dev_skill).setImageResource(R.drawable.asadbek_dtm)
        }

        return view_
    }
}