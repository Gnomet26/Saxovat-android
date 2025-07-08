package com.example.saxovat.AppSystem.ElonlarSystem.Retrofit

import com.example.saxovat.consts.ConstList
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ElonApiServise {
    val const = ConstList()

    val retrofit = Retrofit.Builder()
        .baseUrl(const.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val elonApi: ElonlarApiInterface = retrofit.create(ElonlarApiInterface::class.java)
}