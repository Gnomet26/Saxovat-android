package com.example.saxovat.activityes

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.R
import com.example.saxovat.fragments.base.DevMenuFragment

class YaratuvchilarActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_yaratuvchilar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.developers_layout, DevMenuFragment())
            .commit()
    }
}