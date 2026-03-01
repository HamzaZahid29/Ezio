package com.hyperion.ezio.navigation

sealed class Screen(val route: String){
    data object Home : Screen("home")
}