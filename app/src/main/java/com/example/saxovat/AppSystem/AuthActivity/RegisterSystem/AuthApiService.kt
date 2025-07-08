package com.example.saxovat.AppSystem.AuthActivity.RegisterSystem


import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/auth/register/")
    suspend fun registerUser(@Body registerRequest: RegisterRequest): Response<RegisterResponse>
}