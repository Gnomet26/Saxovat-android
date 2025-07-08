package com.example.saxovat.AppSystem.XizmatlarSystem.Retrofit

import retrofit2.Response
import retrofit2.http.GET

interface XizmatApiInterface {

    @GET("api/xizmat/get_data/")
    suspend fun getXizmat(): Response<List<XizmatlarResponse>>
}