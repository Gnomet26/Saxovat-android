package com.example.saxovat.AppSystem.AuthActivity.LoginSystem

class LoginRepository {

    suspend fun loginUser(loginRequest: LoginRequest):LoginResponse?{
        val response = LoginRetrofitClient.loginApi.loginUser(loginRequest)

        if (response.isSuccessful){
            return response.body()
        }else {

            return null
        }
    }
}