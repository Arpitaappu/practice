package com.example.practice.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice.ui.model.LoginResponse
import com.example.practice.ui.repository.LoginRepository
import com.example.practice.utils.ApiResponseCallback
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginviewModel @Inject constructor(private val loginRepository: LoginRepository) : ViewModel(){
    private val _login =
        MutableStateFlow<ApiResponseCallback<LoginResponse>?>(null)
    val login: StateFlow<ApiResponseCallback<LoginResponse>?> = _login
    fun callLoginApi() {
//        Log.d("Anchal", "callLoginApi: view model "+hashMap)
        viewModelScope.launch {
            loginRepository.callLoginApi().collect {
                _login.value = it
            }
        }
    }
}