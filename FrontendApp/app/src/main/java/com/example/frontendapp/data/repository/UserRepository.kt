package com.example.frontendapp.data.repository

import com.example.frontendapp.data.api.ApiClient
import com.example.frontendapp.data.api.AuthService
import com.example.frontendapp.data.model.*

class UserRepository {

    private val api = ApiClient.retrofit.create(AuthService::class.java)

    suspend fun register(request: RegisterRequest) = api.register(request)

    suspend fun login(request: LoginRequest) = api.login(request)

    suspend fun getUser(token: String, id: String) =
        api.getUser("Bearer $token", id)

    suspend fun updatePhoto(token: String, id: String, photo: String) =
        api.updatePhoto("Bearer $token", id, UpdatePhotoRequest(photo))
}