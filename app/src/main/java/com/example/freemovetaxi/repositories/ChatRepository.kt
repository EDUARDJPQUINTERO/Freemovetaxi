package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.models.MessageModel

class ChatRepository {

    private val messages =
        mutableListOf<MessageModel>()

    fun sendMessage(
        message: MessageModel
    ) {

        messages.add(
            message
        )

    }

    fun loadMessages():
            List<MessageModel> {

        return messages

    }

}