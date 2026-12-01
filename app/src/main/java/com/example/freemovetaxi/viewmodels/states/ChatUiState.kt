package com.example.freemovetaxi.viewmodels.states

import com.example.freemovetaxi.data.models.MessageModel

data class ChatUiState(

    val messages:
    List<MessageModel> =
        emptyList(),

    val currentMessage: String = "",

    val isLoading: Boolean = false

)