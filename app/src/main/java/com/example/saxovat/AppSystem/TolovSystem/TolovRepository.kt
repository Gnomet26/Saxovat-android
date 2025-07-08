package com.example.saxovat.AppSystem.TolovSystem

class TolovRepository {
    suspend fun fetchUserInfo(): TolovResult {
        return TolovClient.apiService.getUserInfo()
    }
}