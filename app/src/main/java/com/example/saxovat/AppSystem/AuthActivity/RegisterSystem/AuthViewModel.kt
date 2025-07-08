package com.example.saxovat.AppSystem.AuthActivity.RegisterSystem

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okio.IOException

class AuthViewModel:ViewModel() {
    private val authRepository = AuthRepository()
    // Bu yerda LiveData orqali UI bilan bog'lanamiz
    val registerResult = MutableLiveData<RegisterResponse>()
    val errorMessage = MutableLiveData<String>()

    fun registerUser(registerRequest: RegisterRequest) {
        viewModelScope.launch {
            try {
                val result = authRepository.registerUser(registerRequest)

                if (result != null) {
                    if (result.message != null) {
                        // Ro'yxatdan o'tish muvaffaqiyatli
                        registerResult.postValue(result)
                    } else {
                        // Xatolik bo'lsa
                        errorMessage.postValue("Xatolik: ${result.tel_raqam ?: result.passport_id}")
                    }
                } else {
                    errorMessage.postValue("Ro'yxatdan o'tishda xato!")
                }
            }catch (_: IOException){
                errorMessage.postValue("Internet aloqsi yo'q")
            } catch (e: retrofit2.HttpException){
                errorMessage.postValue("HTTP xatoligi ${e}")
            } catch (e: Exception){
                errorMessage.postValue("Xatolik ${e}")
            }
        }
    }
}