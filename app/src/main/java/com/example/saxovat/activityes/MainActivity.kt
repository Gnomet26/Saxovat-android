package com.example.saxovat.activityes

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.AppSystem.MainActivity.SettingsToMain
import com.example.saxovat.R
import com.example.saxovat.fragments.base.ChatFragment
import com.example.saxovat.fragments.base.ElonBerishFragment
import com.example.saxovat.fragments.base.ElonlarFragment
import com.example.saxovat.fragments.base.SozlamalarFragment
import com.example.saxovat.fragments.base.TolovFragment
import com.google.android.material.bottomnavigation.BottomNavigationView


class MainActivity : AppCompatActivity() ,SettingsToMain{
    lateinit var elonlarFragment: ElonlarFragment
    lateinit var elonBerishFragment: ElonBerishFragment
    lateinit var chatFragment: ChatFragment
    lateinit var tolovFragment: TolovFragment
    lateinit var sozlamalarFragment: SozlamalarFragment
    lateinit var activeFragment: Fragment
    lateinit var my_prefs:SharedPreferences
    lateinit var prefs_editor: SharedPreferences.Editor

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        my_prefs = getSharedPreferences("AppData", Context.MODE_PRIVATE)
        prefs_editor = my_prefs.edit()
        val theme = my_prefs.getInt("theme",AppCompatDelegate.MODE_NIGHT_NO)

        if (theme == AppCompatDelegate.MODE_NIGHT_NO){
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }else if (theme == AppCompatDelegate.MODE_NIGHT_YES){
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init_fragments()
        init()
        init_bottom_nav()
    }

    private fun init(){
        val setting = my_prefs.getString("switch","no").toString()

        if (setting == "yes"){
            prefs_editor.putString("switch","no")
            prefs_editor.apply()
            supportFragmentManager.beginTransaction()
                .show(sozlamalarFragment)
                .hide(elonlarFragment)
                .hide(elonBerishFragment)
                .hide(chatFragment)
                .hide(tolovFragment)
                .commit()
            activeFragment = sozlamalarFragment

        }else if (setting == "no"){

            prefs_editor.putString("switch","no")
            prefs_editor.apply()
            supportFragmentManager.beginTransaction()
                .show(elonlarFragment)
                .hide(sozlamalarFragment)
                .hide(elonBerishFragment)
                .hide(chatFragment)
                .hide(tolovFragment)
                .commit()
            activeFragment = elonlarFragment
        }
    }

    private fun init_fragments(){

        elonlarFragment = ElonlarFragment()
        elonBerishFragment = ElonBerishFragment()
        chatFragment = ChatFragment()
        tolovFragment = TolovFragment()
        sozlamalarFragment = SozlamalarFragment()

        supportFragmentManager.beginTransaction()
            .add(R.id.base_frame_layout, elonlarFragment).show(elonlarFragment)
            .add(R.id.base_frame_layout, elonBerishFragment).hide(elonBerishFragment)
            .add(R.id.base_frame_layout, chatFragment).hide(chatFragment)
            .add(R.id.base_frame_layout, tolovFragment).hide(tolovFragment)
            .add(R.id.base_frame_layout, sozlamalarFragment).hide(sozlamalarFragment)
            .commit()
        activeFragment = elonlarFragment
    }

    private fun switch_fragment(fragment: Fragment){
        if (activeFragment != fragment){
            supportFragmentManager.beginTransaction()
                .show(fragment)
                .hide(activeFragment)
                .commit()
            activeFragment = fragment
        }
    }

    override fun onChangeTheme(data: Boolean) {
        super.onChangeTheme(data)

        if (data){
            supportFragmentManager.beginTransaction()
                .hide(sozlamalarFragment)
                .remove(elonlarFragment)
                .remove(elonBerishFragment)
                .remove(chatFragment)
                .remove(tolovFragment)
                .remove(sozlamalarFragment)
                .commitNowAllowingStateLoss()
            prefs_editor.putInt("theme", AppCompatDelegate.MODE_NIGHT_NO)
            prefs_editor.apply()
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        }else{
            supportFragmentManager.beginTransaction()
                .hide(sozlamalarFragment)
                .remove(elonlarFragment)
                .remove(elonBerishFragment)
                .remove(chatFragment)
                .remove(tolovFragment)
                .remove(sozlamalarFragment)
                .commitNowAllowingStateLoss()
            prefs_editor.putInt("theme",AppCompatDelegate.MODE_NIGHT_YES)
            prefs_editor.apply()
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)

        }
    }
    private fun init_bottom_nav(){
        findViewById<BottomNavigationView>(R.id.bottomNavigationView).setOnItemSelectedListener { item ->
            when (item.itemId){
                R.id.elonlar_item -> switch_fragment(elonlarFragment)
                R.id.elon_berish_item -> switch_fragment(elonBerishFragment)
                R.id.chat_item -> switch_fragment(chatFragment)
                R.id.tolov_item -> switch_fragment(tolovFragment)
                R.id.sozlamalar_item -> switch_fragment(sozlamalarFragment)
            }
            true
        }
    }

    override fun onChangeToken() {
        super.onChangeToken()
        supportFragmentManager.beginTransaction()
            .hide(sozlamalarFragment)
            .remove(elonlarFragment)
            .remove(elonBerishFragment)
            .remove(chatFragment)
            .remove(tolovFragment)
            .remove(sozlamalarFragment)
            .commit()
    }

    override fun onChangelanguage() {
        supportFragmentManager.beginTransaction()
            .hide(sozlamalarFragment)
            .remove(elonlarFragment)
            .remove(elonBerishFragment)
            .remove(chatFragment)
            .remove(tolovFragment)
            .remove(sozlamalarFragment)
            .commitNowAllowingStateLoss()
        recreate()
        super.onChangelanguage()
    }
}