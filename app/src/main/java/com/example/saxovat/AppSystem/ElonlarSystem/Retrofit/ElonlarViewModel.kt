package com.example.saxovat.AppSystem.ElonlarSystem.Retrofit

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

class ElonlarViewModel: ViewModel() {

    val repository = ElonlarRepository()
    val elonResult = MutableLiveData<DataResponse>()
    val errorMessag = MutableLiveData<String>()

    fun getFirstElonData(){
        viewModelScope.launch {
            try{
                val ress = repository.getFirstElonResult()
                if (ress != null){
                    if (ress.results != null){
                        elonResult.postValue(ress)
                    }else{
                        errorMessag.postValue("Error 1")
                    }
                }else{
                    errorMessag.postValue("Error 2")
                }
            }catch (e: IOException) {
                // Bu internet tarmog'i bilan bog'liq muammo
                errorMessag.postValue("Internet aloqasi yo‘q!")
            } catch (e: HttpException) {
                // HTTP xatoliklar
                errorMessag.postValue("HTTP xato: ${e.code()}")
            } catch (e: Exception) {
                // Qolgan barcha xatolar
                errorMessag.postValue("Xatolik: ${e.message}")
            }
        }
    }fun getNextPage(url: String){
        viewModelScope.launch {
            val ress = repository.getElonsFromUri(url)
            if (ress != null){
                if (ress.results != null){
                    elonResult.postValue(ress)
                }else{
                    errorMessag.postValue("Error 1")
                }
            }else{
                errorMessag.postValue("Error 2")
            }
        }
    }
}