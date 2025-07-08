package com.example.saxovat.AppSystem.ElonBerishSystem

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ElonBerishInterface {
    @Multipart
    @POST("api/content/create/")
    suspend fun uploadImage(
        @Header("Authorization") token: String,
        @Part rasm_1: MultipartBody.Part?,
        @Part rasm_2: MultipartBody.Part?,
        @Part rasm_3: MultipartBody.Part?,
        @Part rasm_4: MultipartBody.Part?,
        @Part passport_old_rasm: MultipartBody.Part?,
        @Part passport_orqa_rasm: MultipartBody.Part?,
        @Part guvohnoma_rasm: MultipartBody.Part?,
        @Part("karta_raqam") kartaRaqam: RequestBody,
        @Part("elon_matni") elonMatni: RequestBody,
        @Part("manzil") manzil: RequestBody
    ): ElonBerishResult

    @GET("api/content/is_verified_me/")
    suspend fun getVerifedMe(
        @Header("Authorization") token: String
    ): VerifedResult

    @POST("api/auth/is_create_content/")
    suspend fun getCreateContent(
        @Header("Authorization") token: String
    ): VerifedResult

    @GET("api/content/get_me/")
    suspend fun getMyElon(
        @Header("Authorization") token: String
    ): ElonResult
}