package com.example.saxovat.AppSystem.StatistikaSystem.Retrofit

import com.example.saxovat.AppSystem.TolovSystem.TolovApiService
import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object StatistikaClient {
    val const = ConstList()

    val apiService: StatistikaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(const.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(StatistikaApiService::class.java)
    }
}