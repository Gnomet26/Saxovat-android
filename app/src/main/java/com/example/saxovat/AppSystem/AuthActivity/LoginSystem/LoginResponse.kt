package com.example.saxovat.AppSystem.AuthActivity.LoginSystem

data class LoginResponse(
    var message:String? = null,
    var user_ism: String? = null,
    var user_familya: String? = null,
    var non_field_errors:List<String>? = null
)
