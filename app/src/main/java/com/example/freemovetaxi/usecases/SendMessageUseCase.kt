package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.MessageModel
import com.example.freemovetaxi.repositories.ChatRepository

class SendMessageUseCase(

    private val repository:
    ChatRepository =
        ChatRepository()

) {

    fun execute(
        message: MessageModel
    ) {

        repository.sendMessage(
            message
        )

    }

}