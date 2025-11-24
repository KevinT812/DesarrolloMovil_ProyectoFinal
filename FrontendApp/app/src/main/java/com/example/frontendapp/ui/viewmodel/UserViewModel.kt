package com.example.frontendapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.frontendapp.data.repository.UserRepository
import com.example.frontendapp.data.model.UserModel
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repo = UserRepository()

    fun getUser(token: String, id: String, onResult: (UserModel?) -> Unit) {
        viewModelScope.launch {
            try {
                println("DEBUG: Getting user with ID: $id")
                val user = repo.getUser(token, id)
                println("DEBUG: User received: ${user != null}")
                println("DEBUG: User photo present: ${user?.photo != null}")
                if (user?.photo != null) {
                    println("DEBUG: Photo length: ${user.photo.length}")
                }
                onResult(user)
            } catch (e: Exception) {
                println("DEBUG: Error in ViewModel getUser: ${e.message}")
                onResult(null)
            }
        }
    }

    fun updatePhoto(token: String, id: String, base64: String, onResult: (UserModel?) -> Unit) {
        viewModelScope.launch {
            try {
                println("DEBUG: Updating photo for user: $id")
                println("DEBUG: Base64 length: ${base64.length}")
                val updatedUser = repo.updatePhoto(token, id, base64)
                println("DEBUG: Photo update successful: ${updatedUser != null}")
                println("DEBUG: Updated user photo present: ${updatedUser?.photo != null}")
                if (updatedUser?.photo != null) {
                    println("DEBUG: Updated photo length: ${updatedUser.photo.length}")
                }
                onResult(updatedUser)
            } catch (e: Exception) {
                println("DEBUG: Error in ViewModel updatePhoto: ${e.message}")
                onResult(null)
            }
        }
    }
}