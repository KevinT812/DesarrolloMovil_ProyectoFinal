package com.example.frontendapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.frontendapp.ui.screens.LoginScreen
import com.example.frontendapp.ui.register.RegisterScreen
import com.example.frontendapp.ui.profile.ProfileScreen

@Composable
fun AppNavHost(nav: NavHostController) {

    NavHost(
        navController = nav,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(onNavigate = { nav.navigate(it) })
        }

        composable("register") {
            RegisterScreen(onNavigate = { nav.navigate(it) })
        }

        composable("profile") {
            ProfileScreen()
        }
    }
}
