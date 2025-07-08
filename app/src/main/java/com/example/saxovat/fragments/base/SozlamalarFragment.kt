package com.example.saxovat.fragments.base

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.saxovat.AppSystem.MainActivity.SettingsToMain
import com.example.saxovat.AppSystem.SozlamalarFragment.TransparentData
import com.example.saxovat.R
import com.example.saxovat.activityes.AuthActivity
import com.example.saxovat.activityes.InfoActivity
import com.example.saxovat.activityes.StatistikaActivity
import com.example.saxovat.activityes.XizmatlarActivity
import com.example.saxovat.activityes.YaratuvchilarActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton

class SozlamalarFragment : Fragment() {

    private var listen: SettingsToMain? = null
    private lateinit var view_: View
    private lateinit var my_prefs: SharedPreferences
    private lateinit var prefs_editor: SharedPreferences.Editor
    private lateinit var auth_btn: TextView
    private lateinit var theme_switch: Switch
    private lateinit var user_fullname: TextView
    private lateinit var user_logo: ImageView
    private lateinit var builder: AlertDialog.Builder
    private lateinit var ism: String
    private lateinit var familya: String
    private lateinit var uz_button: RadioButton
    private lateinit var ru_button: RadioButton
    private lateinit var en_button: RadioButton
    private lateinit var kk_button: RadioButton
    private lateinit var radioGroup: RadioGroup
    private val viewModel: TransparentData by activityViewModels()

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is SettingsToMain) {
            listen = context
        } else {
            throw RuntimeException("$context not found")
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        my_prefs = requireActivity().getSharedPreferences("AppData", Context.MODE_PRIVATE)
        prefs_editor = my_prefs.edit()
        view_ = inflater.inflate(R.layout.fragment_sozlamalar, container, false)
        builder = AlertDialog.Builder(requireActivity())
        user_fullname = view_.findViewById(R.id.user_fullname)
        user_logo = view_.findViewById(R.id.user_logo)
        theme_switch = view_.findViewById(R.id.theme_rejim)
        auth_btn = view_.findViewById(R.id.auth_btn__)



        familya = my_prefs.getString("familya", "").toString()
        ism = my_prefs.getString("ism", "").toString()

        if (!familya.isEmpty()){
            user_fullname.text = "${familya} ${ism}"
            if (familya.get(familya.length-1).toString()  == "a" || familya.get(familya.length-1).toString()  == "a"){
                user_logo.setImageResource(R.drawable.baseline_woman_24)
            }else if (familya.get(familya.length-1).toString() == "v" || familya.get(familya.length-1).toString() == "в"){
                user_logo.setImageResource(R.drawable.baseline_man_24)
            }
        }else{
            user_logo.setImageResource(R.drawable.icon_account_circle_24)
        }

        initialize_switch()
        init_auth()

        view_.findViewById<MaterialButton>(R.id.materialButton).setOnClickListener {
            startActivity(Intent(context, InfoActivity::class.java))
        }

        view_.findViewById<TextView>(R.id.statistika_btn).setOnClickListener {
            startActivity(Intent(context, StatistikaActivity::class.java))
        }

        view_.findViewById<TextView>(R.id.mualliflar_btn).setOnClickListener {
            startActivity(Intent(context, YaratuvchilarActivity::class.java))
        }

        view_.findViewById<TextView>(R.id.xizmatlar_btn).setOnClickListener {
            startActivity(Intent(context, XizmatlarActivity::class.java))
        }

        view_.findViewById<TextView>(R.id.help_btn).setOnClickListener {
            showBottomSheet(R.layout.bottom_sheet)
        }

        view_.findViewById<TextView>(R.id.language_btn).setOnClickListener {
            showBottomSheetLan(R.layout.bottom_sheet_language)
        }
        view_.findViewById<TextView>(R.id.share_btn).setOnClickListener {
            viewModel.ply_console_url.observe(viewLifecycleOwner){url ->
                val shareIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, url)
                    type = "text/plain"
                }

                val chooser = Intent.createChooser(shareIntent, "")
                startActivity(chooser)
            }
        }

        theme_switch.setOnClickListener {
            if (theme_switch.isChecked) {
                prefs_editor.putInt("theme", AppCompatDelegate.MODE_NIGHT_NO)
            } else {
                prefs_editor.putInt("theme", AppCompatDelegate.MODE_NIGHT_YES)
            }
            prefs_editor.putString("switch", "yes").apply()
            prefs_editor.apply()
            listen?.onChangeTheme(theme_switch.isChecked)
        }



        return view_
    }

    private fun initialize_switch() {
        theme_switch.isChecked = my_prefs.getInt("theme", AppCompatDelegate.MODE_NIGHT_NO) == AppCompatDelegate.MODE_NIGHT_NO
    }

    private fun init_auth() {
        val token = my_prefs.getString("authToken", "none").toString()
        if (token != "none") {
            val drawable = ContextCompat.getDrawable(requireContext(), R.drawable.icon_logout_24)
            auth_btn.setText(R.string.tizimdan_chiqish)
            auth_btn.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, null, null, null)
            auth_btn.setOnClickListener {
                builder.setTitle(R.string.diqqat)
                builder.setMessage(R.string.tizimdan_chiqishni_istaysizmi)
                builder.setPositiveButton(R.string.ha) { dialog, _ ->

                    prefs_editor.putString("authToken", "none")
                        .putString("ism", "")
                        .putString("familya", "")
                        .putString("switch", "yes")
                        .apply()
                    listen?.onChangeToken()
                    requireActivity().recreate()
                    dialog.dismiss()
                }

                builder.setNegativeButton(R.string.yoq) { dialog, _ ->

                    dialog.dismiss()
                }
                val alertDialog = builder.create()
                alertDialog.show()
            }
        } else {
            val drawable = ContextCompat.getDrawable(requireContext(), R.drawable.icon_login_24)
            auth_btn.setText(R.string.tizimga_kirish)
            auth_btn.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, null, null, null)
            auth_btn.setOnClickListener {
                startActivity(Intent(context, AuthActivity::class.java))
                requireActivity().finish()
            }
        }
    }

    private fun showBottomSheetLan(layoutId: Int) {
        val bottomSheetDialog = BottomSheetDialog(requireActivity())
        val bottomSheetView = LayoutInflater.from(requireActivity()).inflate(layoutId, null)
        bottomSheetDialog.setContentView(bottomSheetView)
        bottomSheetDialog.show()
        uz_button = bottomSheetView.findViewById<RadioButton>(R.id.uz_btn)
        kk_button = bottomSheetView.findViewById<RadioButton>(R.id.kk_btn)
        ru_button = bottomSheetView.findViewById<RadioButton>(R.id.ru_btn)
        en_button = bottomSheetView.findViewById<RadioButton>(R.id.en_btn)
        val savedLang = my_prefs.getString("app_lan","uz").toString()
        when (savedLang) {
            "uz" -> uz_button.isChecked = true
            "kk" -> kk_button.isChecked = true
            "ru" -> ru_button.isChecked = true
            "en" -> en_button.isChecked = true
        }

        radioGroup = bottomSheetView.findViewById<RadioGroup>(R.id.lan_group)
        radioGroup.setOnCheckedChangeListener { _,item ->
            val selectedLang = when (item) {
                R.id.uz_btn -> "uz"
                R.id.kk_btn -> "kk"
                R.id.ru_btn -> "ru"
                R.id.en_btn -> "en"
                else -> "uz"
            }
            bottomSheetDialog.dismiss()
            check_language(selectedLang)
        }
    }
    private fun showBottomSheet(layoutId: Int){
        val bottomSheetDialog = BottomSheetDialog(requireActivity())
        val bottomSheetView = LayoutInflater.from(requireActivity()).inflate(layoutId, null)
        bottomSheetDialog.setContentView(bottomSheetView)
        bottomSheetDialog.show()
        val telfon_btn = bottomSheetDialog.findViewById<TextView>(R.id.tel_btn)
        val link_btn = bottomSheetDialog.findViewById<TextView>(R.id.link_btn)
        viewModel.connect_tel.observe(viewLifecycleOwner){tel ->
            telfon_btn?.text = tel
        }
        viewModel.connect_url.observe(viewLifecycleOwner){url ->
            link_btn?.text = url.toString()
        }
        telfon_btn?.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.setData(Uri.parse("tel:${telfon_btn.text.toString()}"))
            requireActivity().startActivity(intent)
        }

        link_btn?.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setData(Uri.parse("https://t.me/${link_btn.text.toString()}"))
            requireActivity().startActivity(intent)
        }
    }
    private fun check_language(dat: String){
        prefs_editor.putString("app_lan",dat)
        prefs_editor.putString("switch", "yes").apply()
        prefs_editor.apply()
        listen?.onChangelanguage()
    }
}