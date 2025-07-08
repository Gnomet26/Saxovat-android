package com.example.saxovat.activityes

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.saxovat.AppSystem.AuthActivity.FragmentsToActivityes.FragmentsToAuth
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.R
import com.example.saxovat.fragments.auth.LoginFragment
import com.example.saxovat.fragments.auth.RegisterFragment

class AuthActivity : AppCompatActivity() , FragmentsToAuth {
    lateinit var loginFragment: LoginFragment
    lateinit var registerFragment: RegisterFragment
    private lateinit var activeFragment: Fragment

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_auth)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loginFragment = LoginFragment()
        registerFragment = RegisterFragment()

        supportFragmentManager.beginTransaction()
            .add(R.id.auth_fragment_container, loginFragment).show(loginFragment)
            .add(R.id.auth_fragment_container, registerFragment).hide(registerFragment)
            .commit()
        activeFragment = loginFragment
    }

    override fun onLoginFragment() {
        super.onLoginFragment()

        if (activeFragment != loginFragment){
            supportFragmentManager.beginTransaction()
                .hide(activeFragment)
                .show(loginFragment)
                .commit()
            activeFragment = loginFragment
        }
    }

    override fun onRegisterFragment() {
        super.onRegisterFragment()

        if (activeFragment != registerFragment){
            supportFragmentManager.beginTransaction()
                .hide(activeFragment)
                .show(registerFragment)
                .commit()
            activeFragment = registerFragment
        }
    }
}