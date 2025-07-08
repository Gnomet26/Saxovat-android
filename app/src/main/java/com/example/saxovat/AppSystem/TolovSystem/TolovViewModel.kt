package com.example.saxovat.AppSystem.TolovSystem

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TolovViewModel: ViewModel() {
    private val repository = TolovRepository()

    private val _userInfo = MutableLiveData<TolovResult>()
    val userInfo: LiveData<TolovResult> = _userInfo

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadUserInfo() {
        viewModelScope.launch {
            try {
                val result = repository.fetchUserInfo()
                _userInfo.postValue(result)
            } catch (e: Exception) {
                _error.postValue("Xatolik: ${e.message}")
            }
        }
    }
}