package com.example.freemovetaxi.viewmodels.states

data class AuthUiState(

    val isAuthenticated: Boolean = false,

    val email: String = "",

    val isLoading: Boolean = false,

    val error: String? = null

)