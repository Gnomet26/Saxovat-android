package com.example.saxovat.AppSystem.ElonBerishSystem

import okhttp3.MultipartBody
import okhttp3.RequestBody

class ElonBerishRepository {
    suspend fun uploadImage(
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
        manzil: RequestBody
    ) = ElonBerishObject.api.uploadImage(
        token,
        rasm1,
        rasm2,
        rasm3,
        rasm4,
        passportOld,
        passportOrqa,
        guvohnoma,
        kartaRaqam,
        elonMatni,
        manzil
    )
}