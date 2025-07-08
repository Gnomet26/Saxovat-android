package com.example.saxovat.AppSystem.AuthActivity.LoginSystem

import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object LoginRetrofitClient {
    val const = ConstList()

    val retrofit = Retrofit.Builder()
        .baseUrl(const.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val loginApi: LoginApiService = retrofit.create(LoginApiService::class.java)
}