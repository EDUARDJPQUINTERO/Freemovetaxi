package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.ChatRepository

class LoadMessagesUseCase(

    private val repository:
    ChatRepository =
        ChatRepository()

) {

    fun execute() =
        repository.loadMessages()

}