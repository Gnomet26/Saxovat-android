package com.example.saxovat.fragments.base

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.saxovat.AppSystem.SozlamalarFragment.TransparentData
import com.example.saxovat.AppSystem.TolovSystem.TolovViewModel
import com.example.saxovat.R

class TolovFragment : Fragment() {

    lateinit var view_: View

    lateinit var tolovViewModel: TolovViewModel
    lateinit var karta_raqam_text: TextView
    lateinit var tel_raqam_text: TextView
    lateinit var name_text: TextView
    lateinit var textView4: TextView
    lateinit var swipeRefreshLayout: SwipeRefreshLayout

    lateinit var connect_error_l: ConstraintLayout
    lateinit var data_layout: ConstraintLayout

    private val viewModel: TransparentData by activityViewModels()
    @SuppressLint("SetTextI18n")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        view_ = inflater.inflate(R.layout.fragment_tolov, container, false)
        connect_error_l = view_.findViewById(R.id.connect_error_l)
        data_layout = view_.findViewById(R.id.data_layout)


        karta_raqam_text = view_.findViewById(R.id.karta_raqam_textview)
        tel_raqam_text = view_.findViewById(R.id.tel_raqam_textview)
        name_text = view_.findViewById(R.id.name_textview)
        textView4 = view_.findViewById(R.id.textView4)
        swipeRefreshLayout = view_.findViewById(R.id.swipe_refresh_tolov)

        data_layout.visibility = View.GONE
        connect_error_l.visibility = View.VISIBLE

        swipeRefreshLayout.setOnRefreshListener {
            data_layout.visibility = View.GONE
            connect_error_l.visibility = View.GONE
            tolovViewModel.loadUserInfo()
        }

        tolovViewModel = ViewModelProvider(this).get(TolovViewModel::class.java)

        tolovViewModel.userInfo.observe(viewLifecycleOwner, Observer { response ->
            karta_raqam_text.text = response.karta_raqam.toString()
            name_text.text = response.familya.toString() +" ${response.ism.toString()}"
            tel_raqam_text.text = response.tel_raqam.toString()

            viewModel.setData(
                tel = response.connect_tel.toString(),
                url = response.connect_url.toString(),
                consoleUrl = response.play_console_url.toString(),
            )
            data_layout.visibility = View.VISIBLE
            connect_error_l.visibility = View.GONE
            swipeRefreshLayout.isRefreshing = false
        })

        tolovViewModel.error.observe(viewLifecycleOwner) {
            data_layout.visibility = View.GONE
            connect_error_l.visibility = View.VISIBLE
            swipeRefreshLayout.isRefreshing = false
        }

        tolovViewModel.loadUserInfo()
        return view_
    }
}