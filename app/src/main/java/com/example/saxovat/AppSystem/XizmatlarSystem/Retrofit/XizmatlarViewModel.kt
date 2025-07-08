package com.example.saxovat.AppSystem.XizmatlarSystem.Retrofit

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okio.IOException

class XizmatlarViewModel:ViewModel() {

    val repository = XizmatlarRepository()
    val xizmatlarresult = MutableLiveData<List<XizmatlarResponse>>()
    val errorMessage = MutableLiveData<String>()

    fun getXizmatData(){
        viewModelScope.launch {
            try{
                val ress = repository.getXizmatlar()
                if (ress != null){
                    xizmatlarresult.postValue(ress)
                }else{
                    errorMessage.postValue("Error 1")
                }
            }catch (e:IOException){
                errorMessage.postValue("Internet aloqasi yo'q")
            }catch (e:Exception){
                errorMessage.postValue(""+e.message)
            }
        }
    }
}