package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.usecases.GetProfileUseCase
import com.example.freemovetaxi.usecases.LogoutUseCase

class SessionViewModel : ViewModel() {

    private val getProfileUseCase = GetProfileUseCase()
    private val logoutUseCase = LogoutUseCase()

    var profile by mutableStateOf(UserProfile())
        private set

    var isLoaded by mutableStateOf(false)
        private set

    init {
        getProfileUseCase.execute { result ->
            result.onSuccess { profile = it }
            isLoaded = true
        }
    }

    fun logout() = logoutUseCase.execute()
}