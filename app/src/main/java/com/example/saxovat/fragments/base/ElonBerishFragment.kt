package com.example.saxovat.fragments.base

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.bumptech.glide.Glide
import com.example.saxovat.AppSystem.ElonBerishSystem.ElonBerishObject
import com.example.saxovat.AppSystem.ElonBerishSystem.ElonBerishViewModel
import com.example.saxovat.R
import com.example.saxovat.activityes.AuthActivity
import com.example.saxovat.consts.ConstList
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okio.IOException
import java.io.File
import java.io.FileOutputStream

class ElonBerishFragment: Fragment() {
    lateinit var view_: View
    lateinit var my_prefs: SharedPreferences
    lateinit var prefs_editor: SharedPreferences.Editor
    private lateinit var viewModel: ElonBerishViewModel

    lateinit var kutish_layout: ConstraintLayout
    lateinit var my_elon_layout: ConstraintLayout
    lateinit var noneTokenLayout: ConstraintLayout
    lateinit var notNoneTokenLayout: ConstraintLayout
    lateinit var error_layout: ConstraintLayout

    lateinit var user_image: ImageView
    lateinit var user_name: TextView
    lateinit var data_textView: TextView
    lateinit var karta_textView: TextView
    lateinit var tel_raqam_textview: TextView

    lateinit var swipeRefreshLayout: SwipeRefreshLayout
    lateinit var elon_refresh: SwipeRefreshLayout
    lateinit var upload_progress:ProgressBar
    lateinit var upload_btn: MaterialButton
    lateinit var examp_sc: ScrollView
    lateinit var error_refresh: SwipeRefreshLayout

    private lateinit var contracts: Map<String, ActivityResultLauncher<String>>
    private val partList = mutableMapOf<Int, MultipartBody.Part>()

    private var index = 0
    private val newPath = ArrayList<String>()
    private val consts = ConstList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        view_ = inflater.inflate(R.layout.fragment_elon_berish, container, false)

        kutish_layout = view_.findViewById(R.id.kutish_layout)
        my_elon_layout = view_.findViewById(R.id.my_elon_layout)
        noneTokenLayout = view_.findViewById(R.id.noneTokenLayout)
        notNoneTokenLayout = view_.findViewById(R.id.notNoneTokenLayout)
        error_layout = view_.findViewById(R.id.error_layout)

        user_image = view_.findViewById(R.id.user_image)
        user_name = view_.findViewById(R.id.user_name)
        data_textView = view_.findViewById(R.id.data_textView)
        karta_textView = view_.findViewById(R.id.karta_textView)
        tel_raqam_textview = view_.findViewById(R.id.tel_raqam_textview)
        upload_progress = view_.findViewById(R.id.upload_progress)
        error_refresh = view_.findViewById(R.id.error_refresh)
        upload_progress.visibility = View.GONE

        swipeRefreshLayout = view_.findViewById(R.id.swipe_refresh_)
        elon_refresh = view_.findViewById(R.id.elon_refresh)
        examp_sc = view_.findViewById(R.id.examp_sc)
        examp_sc.setNestedScrollingEnabled(true);

        swipeRefreshLayout.setOnRefreshListener {
            noneTokenLayout.visibility = View.GONE
            notNoneTokenLayout.visibility = View.GONE
            kutish_layout.visibility = View.GONE
            my_elon_layout.visibility = View.GONE
            initialize()
        }

        elon_refresh.setOnRefreshListener {
            noneTokenLayout.visibility = View.GONE
            notNoneTokenLayout.visibility = View.GONE
            kutish_layout.visibility = View.GONE
            my_elon_layout.visibility = View.GONE
            initialize()
        }

        error_refresh.setOnRefreshListener {
            noneTokenLayout.visibility = View.GONE
            notNoneTokenLayout.visibility = View.GONE
            kutish_layout.visibility = View.GONE
            my_elon_layout.visibility = View.GONE
            initialize()
        }

        view_.findViewById<MaterialButton>(R.id.auth_btn).setOnClickListener{
            val intent = Intent(context, AuthActivity::class.java)
            requireActivity().startActivity(intent)
            requireActivity().finish()
        }

        my_prefs = requireActivity().getSharedPreferences("AppData", Context.MODE_PRIVATE)
        prefs_editor = my_prefs.edit()

        viewModel = ViewModelProvider(this)[ElonBerishViewModel::class.java]

        contracts = mapOf(
            "guvohnoma" to registerImagePicker(7, "guvohnoma", "guvohnoma_rasm"),
            "passport_old" to registerImagePicker(5, "passport_old", "passport_old_rasm"),
            "passport_orqa" to registerImagePicker(6, "passport_orqa", "passport_orqa_rasm"),
            "rasm_1" to registerImagePicker(1, "rasm_1", "rasm_1"),
            "rasm_2" to registerImagePicker(2, "rasm_2", "rasm_2"),
            "rasm_3" to registerImagePicker(3, "rasm_3", "rasm_3"),
            "rasm_4" to registerImagePicker(4, "rasm_4", "rasm_4")
        )

        setupButtons()
        initialize()

        upload_btn = view_.findViewById(R.id.upload_btn)

        upload_btn.setOnClickListener {
            handleUpload()
            upload_btn.isEnabled = false
        }

        return view_
    }

    @SuppressLint("ClickableViewAccessibility")
    @OptIn(DelicateCoroutinesApi::class)
    private fun initialize() {
        val token = my_prefs.getString("authToken","none")
        if (token != "none"){
            val token_ = "Token " + my_prefs.getString("authToken","none").toString()

            GlobalScope.launch(Dispatchers.Main){
                try{
                    val createContent = ElonBerishObject.api.getCreateContent(token_)
                    if (createContent.message.toString().toBoolean()){
                        val verifedMe = ElonBerishObject.api.getVerifedMe(token_)
                        if (verifedMe.message.toString().toBoolean()){

                            val elon_data = ElonBerishObject.api.getMyElon(token_)
                            val img1 = view_.findViewById<ImageView>(R.id.user_image)
                            val paths = listOf(
                                consts.BASE_URL+elon_data.rasm_1.toString().removePrefix("/"),
                                consts.BASE_URL+elon_data.rasm_2.toString().removePrefix("/"),
                                consts.BASE_URL+elon_data.rasm_3.toString().removePrefix("/"),
                                consts.BASE_URL+elon_data.rasm_4.toString().removePrefix("/")
                            )

                            newPath.addAll(paths.filter { it != "${consts.BASE_URL}null" })

                            if (newPath.isNotEmpty()) {
                                Glide.with(requireActivity()).load(newPath[index]).fallback(R.drawable.icon_account_box_24).error(R.drawable.icon_account_box_24).into(img1)
                            }
                            view_.findViewById<TextView>(R.id.data_textView).text = elon_data.elon_matni.toString()
                            view_.findViewById<TextView>(R.id.user_name).text = elon_data.familya+" "+elon_data.ism
                            view_.findViewById<TextView>(R.id.karta_textView).text = elon_data.karta_raqam.toString()
                            view_.findViewById<TextView>(R.id.tel_raqam_textview).text = elon_data.tel_raqam.toString()
                            img1.setOnTouchListener { view, touch ->
                                if (touch.action == MotionEvent.ACTION_DOWN && newPath.isNotEmpty()) {
                                    val centerX = view.width / 2
                                    val touchX = touch.x

                                    if (touchX < centerX) {
                                        index = if (index - 1 < 0) newPath.size - 1 else index - 1
                                    } else {
                                        index = (index + 1) % newPath.size
                                    }

                                    Glide.with(requireActivity()).load(newPath[index]).fallback(R.drawable.icon_account_box_24).error(R.drawable.icon_account_box_24).into(img1)
                                }
                                true
                            }

                            noneTokenLayout.visibility = View.GONE
                            notNoneTokenLayout.visibility = View.GONE
                            kutish_layout.visibility = View.GONE
                            my_elon_layout.visibility = View.VISIBLE
                            error_layout.visibility = View.GONE
                            swipeRefreshLayout.isRefreshing = false
                            elon_refresh.isRefreshing = false
                            error_refresh.isRefreshing = false
                        }else{
                            noneTokenLayout.visibility = View.GONE
                            notNoneTokenLayout.visibility = View.GONE
                            kutish_layout.visibility = View.VISIBLE
                            my_elon_layout.visibility = View.GONE
                            error_layout.visibility = View.GONE
                            swipeRefreshLayout.isRefreshing = false
                            elon_refresh.isRefreshing = false
                            error_refresh.isRefreshing = false
                        }
                    }else{
                        noneTokenLayout.visibility = View.GONE
                        notNoneTokenLayout.visibility = View.VISIBLE
                        kutish_layout.visibility = View.GONE
                        my_elon_layout.visibility = View.GONE
                        error_layout.visibility = View.GONE
                        swipeRefreshLayout.isRefreshing = false
                        elon_refresh.isRefreshing = false
                        error_refresh.isRefreshing = false
                    }
                }catch (_:IOException){
                    noneTokenLayout.visibility = View.GONE
                    notNoneTokenLayout.visibility = View.GONE
                    kutish_layout.visibility = View.GONE
                    my_elon_layout.visibility = View.GONE
                    error_layout.visibility = View.VISIBLE
                    swipeRefreshLayout.isRefreshing = false
                    elon_refresh.isRefreshing = false
                    error_refresh.isRefreshing = false
                }
            }
        }else{
            noneTokenLayout.visibility = View.VISIBLE
            notNoneTokenLayout.visibility = View.GONE
            kutish_layout.visibility = View.GONE
            my_elon_layout.visibility = View.GONE
            error_layout.visibility = View.GONE
            swipeRefreshLayout.isRefreshing = false
            elon_refresh.isRefreshing = false
            error_refresh.isRefreshing = false
        }
    }

    private fun setupButtons() {
        val buttonIds = mapOf(
            R.id.guvohnoma_rasm_btn to "guvohnoma",
            R.id.passport_old_rasm to "passport_old",
            R.id.passport_orqa_rasm to "passport_orqa",
            R.id.rasm_1 to "rasm_1",
            R.id.rasm_2 to "rasm_2",
            R.id.rasm_3 to "rasm_3",
            R.id.rasm_4 to "rasm_4"
        )

        buttonIds.forEach { (buttonId, contractKey) ->
            view_.findViewById<MaterialButton>(buttonId)?.setOnClickListener {
                contracts[contractKey]?.launch("image/*")
                it.setBackgroundColor(Color.GREEN)
            }
        }
    }

    private fun handleUpload() {
        val token_ = my_prefs.getString("authToken", "none").toString()
        val kartaText = view_.findViewById<EditText>(R.id.karta_raqam).text.toString()
        val elonText = view_.findViewById<EditText>(R.id.elon_matn).text.toString()
        val manzil_ = view_.findViewById<EditText>(R.id.manzil_matn).text.toString()

        if (token_.isEmpty() || kartaText.isEmpty() || elonText.isEmpty()) {
            Toast.makeText(context, R.string.qayta_urunib_koring, Toast.LENGTH_LONG).show()
            return
        }

        if (partList[5] == null || partList[6] == null || partList[7] == null) {
            Toast.makeText(context, R.string.passporni_togri_kiriting, Toast.LENGTH_LONG).show()
            return
        }

        val token = "Token $token_"
        val kartaRaqam = createRequestBody(kartaText)
        val elonMatni = createRequestBody(elonText)
        val manzil = createRequestBody(manzil_)
        upload_progress.visibility = View.VISIBLE
        viewModel.uploadImages(
            token,
            partList[1], partList[2], partList[3], partList[4],
            partList[5]!!, partList[6]!!, partList[7]!!,
            kartaRaqam, elonMatni, manzil,
            onSuccess = { message ->
                requireActivity().runOnUiThread {

                    upload_progress.visibility = View.GONE
                    upload_btn.isEnabled = true
                    initialize()
                }
            },
            onError = { error ->
                requireActivity().runOnUiThread {
                    Toast.makeText(context, "${R.string.xato} $error", Toast.LENGTH_LONG).show()
                    upload_progress.visibility = View.GONE
                    upload_btn.isEnabled = true
                }
            }
        )
    }

    private fun createRequestBody(s: String): RequestBody =
        s.toRequestBody(MultipartBody.FORM)

    private fun getImage(uri: Uri, fileName: String, key: String): MultipartBody.Part {
        val fileDir = context?.filesDir
        val file = File(fileDir, "$fileName.png")

        context?.contentResolver?.openInputStream(uri)?.use { inputStream ->
            FileOutputStream(file).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        } ?: throw IllegalArgumentException("Faylni o‘qib bo‘lmadi: $uri")

        val body = file.asRequestBody("image/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData(key, file.name, body)
    }

    private fun registerImagePicker(index: Int, fileName: String, key: String): ActivityResultLauncher<String> {
        return registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                partList[index] = getImage(it, fileName, key)
            }
        }
    }
}