package com.example.frontendapp.data.api

import com.example.frontendapp.data.model.*
import retrofit2.http.*

interface AuthService {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @GET("users/{id}")
    suspend fun getUser(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): UserModel

    @PUT("users/{id}/photo")
    suspend fun updatePhoto(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body request: UpdatePhotoRequest
    ): UserModel
}

