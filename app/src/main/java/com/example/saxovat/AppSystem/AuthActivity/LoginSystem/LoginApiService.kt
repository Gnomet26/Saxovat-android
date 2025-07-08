package com.example.saxovat.AppSystem.AuthActivity.LoginSystem

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginApiService {
    @POST("api/auth/login/")
    suspend fun loginUser(@Body loginRequest: LoginRequest): Response<LoginResponse>
}