package com.example.freemovetaxi.data.models

data class UserProfile(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = ROLE_PASSENGER,
    val license: String = "",
    val plate: String = "",
    val vehicle: String = ""
) {
    val isDriver: Boolean get() = role == ROLE_DRIVER

    companion object {
        const val ROLE_PASSENGER = "passenger"
        const val ROLE_DRIVER = "driver"
    }
}