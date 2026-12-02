package com.example.freemovetaxi.navigation

object Routes {

    const val SPLASH = "splash"

    const val LOGIN = "login"

    const val REGISTER = "register"

    const val HOME = "home"

    const val PROFILE = "profile"

    const val CHAT = "chat/{tripId}"

    fun chat(tripId: String) = "chat/$tripId"
}