package com.example.frontendapp.data.model

data class RegisterRequest(
    val name: String,
    val age: Int?,
    val email: String,
    val password: String,
    val photo:  String?
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val userId: String
)

data class UserModel(
    val _id: String,
    val name: String,
    val age: Int?,
    val email: String,
    val photo: String?
)

data class UpdatePhotoRequest(val photo: String)
