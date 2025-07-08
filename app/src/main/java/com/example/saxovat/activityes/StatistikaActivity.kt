package com.example.saxovat.activityes

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.AppSystem.StatistikaSystem.Retrofit.StatistikaViewModel
import com.example.saxovat.R
import com.example.saxovat.ui.app_systems.StatistikaFragment.CircleDiagram

class StatistikaActivity : AppCompatActivity() {

    lateinit var yordam_beruvchi_text: TextView
    lateinit var yordam_oluvchilar_text: TextView
    lateinit var reflesh_layout: SwipeRefreshLayout
    lateinit var data_layout: ConstraintLayout
    lateinit var error_layout: ConstraintLayout

    lateinit var statistikaViewModel: StatistikaViewModel

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_statistika)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val circleDiagramView = findViewById<CircleDiagram>(R.id.circleDiagramView)

        reflesh_layout = findViewById(R.id.reflesh_layout_)
        yordam_beruvchi_text = findViewById(R.id.yordam_beruvchilar)
        yordam_oluvchilar_text = findViewById(R.id.yordam_oluvchilar)

        data_layout = findViewById(R.id.data_layout)
        error_layout = findViewById(R.id.error_layout)

        data_layout.visibility = View.GONE
        error_layout.visibility = View.GONE

        statistikaViewModel = ViewModelProvider(this).get(StatistikaViewModel::class.java)

        reflesh_layout.setOnRefreshListener {
            data_layout.visibility = View.GONE
            error_layout.visibility = View.GONE
            statistikaViewModel.loadStatistikaInfo()
        }

        statistikaViewModel.statistikaResult.observe(this, Observer { response ->

            circleDiagramView.setData(
                numbers = listOf(response.yordam_oluvchilar.toString().toInt(), response.yordam_beruvchilar.toString().toInt()),
                colors = listOf("#09C200", "#1151FF"),
                listOf(R.drawable.icon_yordam_oluvchi_24, R.drawable.icon_yordam_beruvchi_24)
            )

            yordam_oluvchilar_text.text = "${getString(R.string.yordam_oluvchilar)} - ${response.yordam_oluvchilar.toString()}"
            yordam_beruvchi_text.text = "${getString(R.string.yordam_beruvchilar)}r - ${response.yordam_beruvchilar.toString()}"
            data_layout.visibility = View.VISIBLE
            error_layout.visibility = View.GONE
            reflesh_layout.isRefreshing = false
        })

        statistikaViewModel.error.observe(this) {
            data_layout.visibility = View.GONE
            error_layout.visibility = View.VISIBLE
            reflesh_layout.isRefreshing = false
        }

        statistikaViewModel.loadStatistikaInfo()
    }
}