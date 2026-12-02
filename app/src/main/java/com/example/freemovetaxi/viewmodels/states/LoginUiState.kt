package com.example.freemovetaxi.viewmodels.states

data class LoginUiState(

    val email: String = "",

    val password: String = "",

    val isLoading: Boolean = false,

    val isAuthenticated: Boolean = false,

    val error: String? = null

)