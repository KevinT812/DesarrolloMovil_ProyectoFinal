package com.example.frontendapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.frontendapp.data.repository.UserRepository

import android.util.Log
import com.example.frontendapp.data.model.LoginRequest
import com.example.frontendapp.data.model.AuthResponse

import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = UserRepository()

    fun login(email: String, password: String, onResult: (AuthResponse?) -> Unit) {
        viewModelScope.launch {
            try {
                val response = repository.login(LoginRequest(email, password))
                Log.d("LoginSuccess", "Response: $response")
                onResult(response)
            } catch (e: Exception) {
                Log.e("LoginError", "Error en login", e)
                onResult(null)
            }
        }
    }

    fun register(name: String, age: Int?, email: String, password: String, photo: String?, onResult: (AuthResponse?) -> Unit) {
        viewModelScope.launch {
            try {
                val response = repository.register(
                    com.example.frontendapp.data.model.RegisterRequest(name, age, email, password, photo)
                )
                Log.d("RegisterSuccess", "Response: $response")
                onResult(response)
            } catch (e: Exception) {
                Log.e("RegisterError", "Error en register", e)
                onResult(null)
            }
        }
    }
}
