package com.example.saxovat.AppSystem.ElonlarSystem.Retrofit

data class DataResponse(
    var count: Int? = null,
    var next: String? = null,
    var previous: String? = null,
    var results: List<Response>? = null
)