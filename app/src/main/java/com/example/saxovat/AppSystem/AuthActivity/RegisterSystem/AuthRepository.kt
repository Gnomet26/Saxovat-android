package com.example.saxovat.AppSystem.AuthActivity.RegisterSystem

import android.util.Log

class AuthRepository {

    suspend fun registerUser(registerRequest: RegisterRequest):RegisterResponse?{
        val response = RetrofitClient.authApi.registerUser(registerRequest)

        if (response.isSuccessful) {
            // Ro'yxatga olish muvaffaqiyatli bo'lsa
            return response.body()
        } else {
            // Agar javobda xatoliklar bo'lsa, xatoliklarni qaytarish
            val errorResponse = response.errorBody()?.string()
            // Xatoliklarni qaytarish uchun o'zingizga moslab ishlating
            Log.e("AuthError", "Error: $errorResponse")
            return null
        }
    }
}