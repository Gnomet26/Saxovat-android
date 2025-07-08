package com.example.saxovat.AppSystem.StatistikaSystem.Retrofit

class StatistikaRepocitory {
    suspend fun statistikaInfo(): StatistikaResult{
        return StatistikaClient.apiService.getStatistika()
    }
}