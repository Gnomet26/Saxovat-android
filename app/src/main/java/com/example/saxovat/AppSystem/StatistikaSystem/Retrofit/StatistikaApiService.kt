package com.example.saxovat.AppSystem.StatistikaSystem.Retrofit

import retrofit2.http.GET

interface StatistikaApiService {

    @GET("api/auth/statistika/")
    suspend fun getStatistika(): StatistikaResult
}