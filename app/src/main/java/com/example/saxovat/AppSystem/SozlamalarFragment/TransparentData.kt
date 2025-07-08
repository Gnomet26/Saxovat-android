package com.example.saxovat.AppSystem.SozlamalarFragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TransparentData : ViewModel() {

    private val _connect_tel = MutableLiveData<String>()
    val connect_tel: LiveData<String> = _connect_tel

    private val _connect_url = MutableLiveData<String>()
    val connect_url: LiveData<String> = _connect_url

    private val _ply_console_url = MutableLiveData<String>()
    val ply_console_url: LiveData<String> = _ply_console_url

    fun setData(tel: String, url: String, consoleUrl: String) {
        _connect_tel.value = tel
        _connect_url.value = url
        _ply_console_url.value = consoleUrl
    }
}