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
import androidx.lifecycle.ViewModelProvider
import com.example.saxovat.AppSystem.AuthActivity.FragmentsToActivityes.FragmentsToAuth
import com.example.saxovat.AppSystem.AuthActivity.LoginSystem.LoginRequest
import com.example.saxovat.AppSystem.AuthActivity.LoginSystem.LoginViewModel
import com.example.saxovat.R
import com.example.saxovat.activityes.MainActivity
import com.google.android.material.button.MaterialButton

class LoginFragment : Fragment() {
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

    lateinit var view_:View
    private lateinit var loginViewModel: LoginViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        my_prefs = requireActivity().getSharedPreferences("AppData", Context.MODE_PRIVATE)
        prefs_editor = my_prefs.edit()
        view_ = inflater.inflate(R.layout.fragment_login, container, false)

        view_.findViewById<TextView>(R.id.register).setOnClickListener {
            listen?.onRegisterFragment()
        }
        view_.findViewById<MaterialButton>(R.id.login_btn).setOnClickListener {
            view_.findViewById<MaterialButton>(R.id.login_btn).isEnabled=false
            view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.VISIBLE
            login()
        }

        loginViewModel = ViewModelProvider(this).get(LoginViewModel::class.java)

        loginViewModel.loginResult.observe(viewLifecycleOwner) { response ->
            if (response.message != null) {
                prefs_editor.putString("authToken",response.message.toString())
                prefs_editor.apply()
                prefs_editor.putString("ism", response.user_ism.toString())
                prefs_editor.apply()
                prefs_editor.putString("familya", response.user_familya.toString())
                prefs_editor.apply()
                view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.INVISIBLE
                Toast.makeText(context, R.string.tizimga_kirdingiz, Toast.LENGTH_SHORT)
                    .show()

                val intent = Intent(context, MainActivity::class.java)
                startActivity(intent)
                requireActivity().finish()
            }
        }

        loginViewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            view_.findViewById<MaterialButton>(R.id.login_btn).isEnabled=true
            view_.findViewById<ProgressBar>(R.id.progress_bar).visibility= View.INVISIBLE
            Toast.makeText(context, "" + error, Toast.LENGTH_SHORT).show()
        }
        return view_
    }
    private fun login(){
        val id_str: String = view_.findViewById<EditText>(R.id.passport_id_edit).text.toString()
        val passwd_str: String = view_.findViewById<EditText>(R.id.password_edit).text.toString()

        if (id_str != "" && passwd_str != ""){
            val loginRequest = LoginRequest(
                passport_id = id_str,
                password = passwd_str
            )
            loginViewModel.loginUser(loginRequest)
        }else{
            Toast.makeText(context, R.string.qayta_urunib_koring, Toast.LENGTH_SHORT).show()
        }
    }
}