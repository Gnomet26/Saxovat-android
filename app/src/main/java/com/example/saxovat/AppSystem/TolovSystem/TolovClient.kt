package com.example.saxovat.AppSystem.TolovSystem

import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object TolovClient {
    val const = ConstList()

    val apiService: TolovApiService by lazy {
        Retrofit.Builder()
            .baseUrl(const.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TolovApiService::class.java)
    }
}