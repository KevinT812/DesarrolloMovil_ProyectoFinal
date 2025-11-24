package com.example.frontendapp.utils

import android.content.Context

class Preferences(context: Context) {
    private val sharedPref = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        println("DEBUG: Saving token: ${token.take(10)}...")
        sharedPref.edit().putString("user_token", token).apply()
    }

    fun getToken(): String? {
        val token = sharedPref.getString("user_token", null)
        println("DEBUG: Retrieved token: ${token?.take(10)}...")
        return token
    }

    fun saveUserId(userId: String) {
        println("DEBUG: Saving userId: $userId")
        sharedPref.edit().putString("user_id", userId).apply()
    }

    fun getUserId(): String? {
        return sharedPref.getString("user_id", null)
    }
}