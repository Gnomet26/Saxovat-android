package com.example.saxovat.fragments.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.saxovat.AppSystem.ElonlarSystem.Retrofit.ElonlarViewModel
import com.example.saxovat.R
import com.example.saxovat.consts.ConstList
import com.example.saxovat.ui.app_systems.ElonlarFragment.RecyclerView.ElonAdapter

class ElonlarFragment : Fragment() {

    private lateinit var view_: View
    private lateinit var elonlarViewModel: ElonlarViewModel
    private lateinit var elon_items: RecyclerView
    private lateinit var elonAdapter: ElonAdapter
    private lateinit var elonLayout: ConstraintLayout
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout

    private var isLoading = true
    private var nextPageUrl: String? = null

    private val consts = ConstList()
    private lateinit var errorLayout: ConstraintLayout

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        view_ = inflater.inflate(R.layout.fragment_elonlar, container, false)

        initViews()
        setupRecyclerView()
        setupViewModel()
        setupSwipeToRefresh()

        elonlarViewModel.getFirstElonData()

        return view_
    }

    private fun initViews() {
        elon_items = view_.findViewById(R.id.elon_recyclerview)
        elonLayout = view_.findViewById(R.id.elonLayout)
        swipeRefreshLayout = view_.findViewById(R.id.swipe_refresh)
        errorLayout = view_.findViewById(R.id.connect_error_l)
    }

    private fun setupRecyclerView() {
        elonAdapter = ElonAdapter(
            requireContext(),
            arrayListOf(), arrayListOf(), arrayListOf(), arrayListOf(),
            arrayListOf(), arrayListOf(), arrayListOf(), arrayListOf()
        )

        val layoutManager = GridLayoutManager(context, 2)
        elon_items.layoutManager = layoutManager
        elon_items.adapter = elonAdapter

        elon_items.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(rv, dx, dy)

                if (!rv.canScrollVertically(1) && !isLoading && nextPageUrl != null) {
                    isLoading = true
                    elonlarViewModel.getNextPage(nextPageUrl!!)
                }
            }
        })
    }

    private fun setupViewModel() {
        errorLayout.visibility = View.GONE
        elonlarViewModel = ViewModelProvider(this)[ElonlarViewModel::class.java]

        elonlarViewModel.elonResult.observe(viewLifecycleOwner) { response ->
            isLoading = false
            swipeRefreshLayout.isRefreshing = false

            val results = response.results ?: emptyList()

            val new_names = arrayListOf<String>()
            val new_img1 = arrayListOf<String>()
            val new_img2 = arrayListOf<String>()
            val new_img3 = arrayListOf<String>()
            val new_img4 = arrayListOf<String>()
            val new_elon_data = arrayListOf<String>()
            val new_tel = arrayListOf<String>()
            val new_card = arrayListOf<String>()

            for (item in results) {
                var path_1: String
                var path_2: String
                var path_3: String
                var path_4: String
                path_1 = try{
                    (consts.BASE_URL + item.rasm_1.removePrefix("/"))
                }catch (_:Exception){
                    ""
                }
                path_2 = try{
                    (consts.BASE_URL + item.rasm_2.removePrefix("/"))
                }catch (_:Exception){
                    ""
                }
                path_3 = try{
                    (consts.BASE_URL + item.rasm_3.removePrefix("/"))
                }catch (_:Exception){
                    ""
                }
                path_4 = try{
                    (consts.BASE_URL + item.rasm_4.removePrefix("/"))
                }catch (_:Exception){
                    ""
                }

                new_names.add("${item.familya} ${item.ism}")
                new_img1.add(path_1)
                new_img2.add(path_2)
                new_img3.add(path_3)
                new_img4.add(path_4)
                new_elon_data.add(item.elon_matni)
                new_tel.add(item.tel_raqam)
                new_card.add(item.karta_raqam)
            }

            elonAdapter.addItems(
                new_names,
                new_img1,
                new_img2,
                new_img3,
                new_img4,
                new_elon_data,
                new_tel,
                new_card
            )

            errorLayout.visibility = View.GONE
            elonLayout.visibility = View.VISIBLE

            nextPageUrl = response.next
        }

        elonlarViewModel.errorMessag.observe(viewLifecycleOwner) {
            isLoading = false
            swipeRefreshLayout.isRefreshing = false
            errorLayout.visibility = View.VISIBLE
        }
    }

    private fun setupSwipeToRefresh() {
        swipeRefreshLayout.setOnRefreshListener {
            elonAdapter.clearItems()
            nextPageUrl = null
            isLoading = false
            elonlarViewModel.getFirstElonData()
        }
    }
}