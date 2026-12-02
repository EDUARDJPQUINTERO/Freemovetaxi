package com.example.freemovetaxi.viewmodels.states

data class RegisterUiState(

    val name: String = "",

    val email: String = "",

    val phone: String = "",

    val isLoading: Boolean = false,

    val isAuthenticated: Boolean = false,

    val error: String? = null

)