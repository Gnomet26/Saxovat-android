package com.example.saxovat.fragments.auth

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.saxovat.AppSystem.AuthActivity.FragmentsToActivityes.FragmentsToAuth
import com.example.saxovat.AppSystem.AuthActivity.RegisterSystem.AuthViewModel
import com.example.saxovat.AppSystem.AuthActivity.RegisterSystem.RegisterRequest
import com.example.saxovat.R
import com.example.saxovat.activityes.MainActivity
import com.google.android.material.button.MaterialButton

class RegisterFragment : Fragment() {
    var listen: FragmentsToAuth? = null

    lateinit var my_prefs: SharedPreferences
    lateinit var prefs_editor: SharedPreferences.Editor

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is FragmentsToAuth){
            listen = context
        }else{
            throw RuntimeException("$context not excepted")
        }
    }

    lateinit var view_: View

    private lateinit var authViewModel: AuthViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        my_prefs = requireActivity().getSharedPreferences("AppData", Context.MODE_PRIVATE)
        prefs_editor = my_prefs.edit()
        view_ = inflater.inflate(R.layout.fragment_register, container, false)

        view_.findViewById<TextView>(R.id.login).setOnClickListener {
            listen?.onLoginFragment()
        }

        authViewModel = ViewModelProvider(this).get(AuthViewModel::class.java)

        authViewModel.registerResult.observe(viewLifecycleOwner, Observer { response ->

            if (response.message != null) {

                prefs_editor.putString("authToken", response.message)
                prefs_editor.putString("ism", view_.findViewById<EditText>(R.id.ism_edittext).text.toString())
                prefs_editor.putString("familya", view_.findViewById<EditText>(R.id.familya_edittext).text.toString())
                prefs_editor.apply()
                Toast.makeText(context, R.string.hisob_yaratildi,Toast.LENGTH_SHORT).show()

                val intent = Intent(context, MainActivity::class.java)
                startActivity(intent)
                requireActivity().finish()
            }
        })

        authViewModel.errorMessage.observe(viewLifecycleOwner, Observer { error ->
            Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
        })


        view_.findViewById<MaterialButton>(R.id.register_btn).setOnClickListener {
            view_.findViewById<MaterialButton>(R.id.register).isEnabled=false
            view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.VISIBLE
            register()
        }

        return view_
    }

    private fun register() {

        val ism_str: String = view_.findViewById<EditText>(R.id.ism_edittext).text.toString()
        val familya_str: String = view_.findViewById<EditText>(R.id.familya_edittext).text.toString()
        val tel_raqam_str: String = view_.findViewById<EditText>(R.id.tel_number_edittext).text.toString()
        val id_str: String = view_.findViewById<EditText>(R.id.passport_id_edittext).text.toString()
        val pass_1_str: String = view_.findViewById<EditText>(R.id.parol_1_edittext).text.toString()
        val pass_2_str: String = view_.findViewById<EditText>(R.id.parol_2_edittext).text.toString()

        if (ism_str != "" && familya_str != "" && tel_raqam_str != "" && id_str != "" && pass_1_str != "" && pass_2_str != ""){
            if (pass_1_str == pass_2_str){
                val registerRequest = RegisterRequest(
                    ism = ism_str,
                    familya = familya_str,
                    tel_raqam = "+998"+tel_raqam_str,
                    passport_id = id_str,
                    password = pass_1_str
                )
                authViewModel.registerUser(registerRequest)
            }
            else{
                view_.findViewById<MaterialButton>(R.id.register).isEnabled=true
                view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.INVISIBLE
                Toast.makeText(context, R.string.parol_togri_kiriting,Toast.LENGTH_SHORT).show()
            }
        }else{
            view_.findViewById<MaterialButton>(R.id.register).isEnabled=true
            view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.INVISIBLE
            Toast.makeText(context, R.string.qayta_urunib_koring, Toast.LENGTH_SHORT).show()
        }
    }
}