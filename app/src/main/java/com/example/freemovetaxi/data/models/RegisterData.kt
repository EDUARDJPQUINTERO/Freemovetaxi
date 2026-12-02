package com.example.freemovetaxi.data.models

data class RegisterData(
    val email: String,
    val password: String,
    val name: String,
    val phone: String,
    val isDriver: Boolean = false,
    val license: String = "",
    val plate: String = "",
    val vehicle: String = ""
)