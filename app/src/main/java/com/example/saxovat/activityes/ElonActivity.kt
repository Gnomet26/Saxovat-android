package com.example.saxovat.activityes

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.MotionEvent
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.R

class ElonActivity : AppCompatActivity() {

    private var index = 0
    private val newPath = ArrayList<String>()

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_elon)

        val ismFamilya = intent.getStringExtra("ism_familya")
        val elonData = intent.getStringExtra("elon_data")
        val telRaqam = intent.getStringExtra("tel_raqam")
        val kartaRaqam = intent.getStringExtra("karta_raqam")

        findViewById<TextView>(R.id.user_name).text = ismFamilya
        findViewById<TextView>(R.id.data_textView).text = elonData
        findViewById<TextView>(R.id.karta_textView).text = kartaRaqam
        findViewById<TextView>(R.id.tel_raqam_textview).text = telRaqam

        val img1 = findViewById<ImageView>(R.id.user_image)

        val paths = listOf(
            intent.getStringExtra("elon_rasm").toString(),
            intent.getStringExtra("elon_rasm2").toString(),
            intent.getStringExtra("elon_rasm3").toString(),
            intent.getStringExtra("elon_rasm4").toString()
        )
        newPath.addAll(paths.filter { it != "" })

        if (newPath.isNotEmpty()) {
            Glide.with(this)
                .load(newPath[index])
                .placeholder(R.drawable.icon_account_box_24)
                .fallback(R.drawable.icon_account_box_24)
                .error(R.drawable.icon_account_box_24)
                .into(img1)
        }

        img1.setOnTouchListener { view, touch ->
            if (touch.action == MotionEvent.ACTION_DOWN && newPath.isNotEmpty()) {
                val centerX = view.width / 2
                val touchX = touch.x

                if (touchX < centerX) {

                    index = if (index - 1 < 0) newPath.size - 1 else index - 1
                } else {

                    index = (index + 1) % newPath.size
                }

                Glide.with(this)
                    .load(newPath[index])
                    .placeholder(R.drawable.icon_account_box_24)
                    .fallback(R.drawable.icon_account_box_24)
                    .error(R.drawable.icon_account_box_24)
                    .into(img1)
            }
            true
        }
    }
}
