package com.example.saxovat.activityes

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.saxovat.AppSystem.LanguageSettings.LocaleHelper
import com.example.saxovat.AppSystem.XizmatlarSystem.RecyclerView.XizmatlarAdapter
import com.example.saxovat.AppSystem.XizmatlarSystem.Retrofit.XizmatlarViewModel
import com.example.saxovat.R
import com.example.saxovat.consts.ConstList

class XizmatlarActivity : AppCompatActivity() {

    lateinit var swipeRefreshLayout: SwipeRefreshLayout
    lateinit var recyclerView: RecyclerView
    lateinit var xizmatlarViewModel: XizmatlarViewModel
    lateinit var xizmatlarAdapter: XizmatlarAdapter
    private var isLoading: Boolean = true
    private val consts = ConstList()

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppData", Context.MODE_PRIVATE)

        val lang = prefs.getString("app_lan","uz").toString() // "uz" "en" "ru" "kk"
        val updatedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(updatedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_xizmatlar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init_views()
        setup_recyclerView()
        setup_viewModel()
        setupRefreshLayout()

        xizmatlarViewModel.getXizmatData()
    }

    private fun setupRefreshLayout() {
        swipeRefreshLayout.setOnRefreshListener {
            xizmatlarAdapter.clearItem()
            isLoading = false
            xizmatlarViewModel.getXizmatData()
        }
    }

    private fun setup_recyclerView() {
        xizmatlarAdapter = XizmatlarAdapter(
            this,this, arrayListOf(),arrayListOf(),arrayListOf()
        )
        val layoutManager = GridLayoutManager(this,3)
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = xizmatlarAdapter
    }

    private fun setup_viewModel() {
        xizmatlarViewModel = ViewModelProvider(this)[XizmatlarViewModel::class.java]
        xizmatlarViewModel.xizmatlarresult.observe(this){response ->
            isLoading = false
            swipeRefreshLayout.isRefreshing = false

            val xizmat_nome = arrayListOf<String>()
            val xizmat_icon = arrayListOf<String>()
            val xizmat_path = arrayListOf<String>()

            for(data in response){
                xizmat_nome.add(data.xizmat_nomi)
                xizmat_icon.add(consts.BASE_URL + data.icon.removePrefix("/"))
                xizmat_path.add(data.path_urll)
            }

            xizmatlarAdapter.addItem(xizmat_nome, xizmat_icon, xizmat_path)
        }
        xizmatlarViewModel.errorMessage.observe(this){
            isLoading = false
            swipeRefreshLayout.isRefreshing = false
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }
    }

    private fun init_views(){
        swipeRefreshLayout = findViewById(R.id.swipe_refresh)
        recyclerView = findViewById(R.id.xizmatlar_recyclerview)
    }
}