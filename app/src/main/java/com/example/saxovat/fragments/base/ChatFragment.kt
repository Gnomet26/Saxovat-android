package com.example.saxovat.fragments.base

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.example.saxovat.R
import com.google.android.material.button.MaterialButton

class ChatFragment : Fragment() {
    lateinit var view_:View
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        view_ =  inflater.inflate(R.layout.fragment_chat, container, false)

        view_.findViewById<MaterialButton>(R.id.chat_btn).setOnClickListener{
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = "https://t.me/imkoniyati_cheklanganla_r".toUri()
            requireActivity().startActivity(intent)
        }

        return view_
    }

}