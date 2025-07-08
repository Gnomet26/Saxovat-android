package com.example.saxovat.AppSystem.ElonBerishSystem

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody

class ElonBerishViewModel(
    private val repository: ElonBerishRepository = ElonBerishRepository()

): ViewModel() {

    fun uploadImages(
        token: String,
        rasm1: MultipartBody.Part?,
        rasm2: MultipartBody.Part?,
        rasm3: MultipartBody.Part?,
        rasm4: MultipartBody.Part?,
        passportOld: MultipartBody.Part?,
        passportOrqa: MultipartBody.Part?,
        guvohnoma: MultipartBody.Part?,
        kartaRaqam: RequestBody,
        elonMatni: RequestBody,
        manzil: RequestBody,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val response = repository.uploadImage(
                    token, rasm1, rasm2, rasm3, rasm4,
                    passportOld, passportOrqa, guvohnoma, kartaRaqam, elonMatni,manzil
                )
                onSuccess(response.message)
            } catch (e: Exception) {
                onError(e.localizedMessage ?: "Xatolik yuz berdi")
            }
        }
    }
}