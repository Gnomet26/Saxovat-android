package com.example.saxovat.AppSystem.XizmatlarSystem.Retrofit

import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object XizmatlarApiServise {

    val const = ConstList()

    val retrofit = Retrofit.Builder()
        .baseUrl(const.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val xizmatlarApi: XizmatApiInterface = retrofit.create(XizmatApiInterface::class.java)
}