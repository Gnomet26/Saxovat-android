package com.example.saxovat.AppSystem.StatistikaSystem.Retrofit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class StatistikaViewModel: ViewModel() {
    private val repository = StatistikaRepocitory()

    private val _statistikainfo = MutableLiveData<StatistikaResult>()
    val statistikaResult: LiveData<StatistikaResult> = _statistikainfo

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadStatistikaInfo() {
        viewModelScope.launch {
            try {
                val result = repository.statistikaInfo()
                _statistikainfo.postValue(result)
            } catch (e: Exception) {
                _error.postValue("Xatolik: ${e.message}")
            }
        }
    }
}