package com.example.saxovat.AppSystem.XizmatlarSystem.Retrofit

class XizmatlarRepository{

    suspend fun getXizmatlar(): List<XizmatlarResponse>? {

        val response = XizmatlarApiServise.xizmatlarApi.getXizmat()

        if (response.isSuccessful){
            return response.body()
        }else{
            return null
        }
    }
}