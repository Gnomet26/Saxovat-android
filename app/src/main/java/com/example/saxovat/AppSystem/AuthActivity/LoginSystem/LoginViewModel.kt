package com.example.saxovat.AppSystem.AuthActivity.LoginSystem

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

class LoginViewModel:ViewModel() {
    val repository = LoginRepository()
    val loginResult = MutableLiveData<LoginResponse>()
    val errorMessage = MutableLiveData<String>()

    fun loginUser(loginRequest:LoginRequest){
        viewModelScope.launch {
            try {
                val result = repository.loginUser(loginRequest)

                if (result != null){
                    if (result.message != null){
                        loginResult.postValue(result)
                    }else{
                        errorMessage.postValue(result.non_field_errors.toString())
                    }
                }else{
                    errorMessage.postValue("Connection Error")
                }
            } catch (_: IOException){
                errorMessage.postValue("Internet aloqasi yo'q")
            } catch (e: HttpException){
                errorMessage.postValue("HTTP xatoligi ${e}")
            } catch (e: Exception){
                errorMessage.postValue("Xatolik ${e}")
            }
        }
    }
}