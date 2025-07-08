package com.example.saxovat.AppSystem.ElonlarSystem.Retrofit

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface ElonlarApiInterface {

    @GET("/api/content/all/")
    suspend fun getFirstElons(): Response<DataResponse>

    @GET
    suspend fun getElonsFromUri(@Url url: String): Response<DataResponse>
}