package com.example.saxovat.AppSystem.TolovSystem

import retrofit2.http.GET

interface TolovApiService {
    @GET("api/utils/get_data/")
    suspend fun getUserInfo(): TolovResult
}