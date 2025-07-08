package com.example.saxovat.AppSystem.ElonlarSystem.Retrofit

class ElonlarRepository {

    suspend fun getFirstElonResult(): DataResponse? {
        val response = ElonApiServise.elonApi.getFirstElons()

        if (response.isSuccessful){
            return response.body()
        }else{
            return null
        }
    }
    suspend fun getElonsFromUri(url: String): DataResponse?{
        val response = ElonApiServise.elonApi.getElonsFromUri(url)
        if (response.isSuccessful){
            return response.body()
        }else{
            return null
        }
    }
}