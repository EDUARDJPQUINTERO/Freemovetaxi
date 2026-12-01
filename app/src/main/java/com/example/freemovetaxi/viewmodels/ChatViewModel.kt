package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.*

import androidx.lifecycle.ViewModel

import com.example.freemovetaxi.data.models.MessageModel
import com.example.freemovetaxi.usecases.LoadMessagesUseCase
import com.example.freemovetaxi.usecases.SendMessageUseCase

import com.example.freemovetaxi.viewmodels.states.ChatUiState

class ChatViewModel : ViewModel() {

    private val sendMessageUseCase =
        SendMessageUseCase()

    private val loadMessagesUseCase =
        LoadMessagesUseCase()

    var chatState by mutableStateOf(
        ChatUiState()
    )
        private set

    init {

        loadInitialMessages()

    }
    fun updateMessage(
        value: String
    ) {

        chatState =
            chatState.copy(
                currentMessage = value
            )

    }

    fun sendMessage() {

        if (
            chatState.currentMessage.isBlank()
        ) return

        val message =

            MessageModel(

                id =
                    System.currentTimeMillis()
                        .toString(),

                senderId = "USER001",

                receiverId = "DRIVER001",

                message =
                    chatState.currentMessage,

                timestamp =
                    System.currentTimeMillis()

            )

        sendMessageUseCase.execute(
            message
        )

        chatState =
            chatState.copy(
                messages =
                    loadMessagesUseCase.execute(),

                currentMessage = ""
            )

    }
    private fun loadInitialMessages() {

        chatState =
            chatState.copy(

                messages = listOf(

                    MessageModel(

                        id = "1",

                        senderId = "DRIVER001",

                        receiverId = "USER001",

                        message =
                            "Hola, voy en camino.",

                        timestamp =
                            System.currentTimeMillis()

                    )

                )

            )

    }
}