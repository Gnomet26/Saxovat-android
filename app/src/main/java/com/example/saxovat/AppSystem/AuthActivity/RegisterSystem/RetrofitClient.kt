package com.example.saxovat.AppSystem.AuthActivity.RegisterSystem

import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val consts = ConstList()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(consts.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApiService = retrofit.create(AuthApiService::class.java)
}