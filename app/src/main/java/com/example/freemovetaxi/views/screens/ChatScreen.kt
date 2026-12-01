package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.layout.*

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freemovetaxi.viewmodels.ChatViewModel
import com.example.freemovetaxi.views.components.TaxiButton
import androidx.compose.foundation.background

import com.example.freemovetaxi.views.theme.TaxiBackground
import androidx.compose.material3.CardDefaults

import com.example.freemovetaxi.views.theme.TaxiYellow
@Composable
fun ChatScreen(
    navController: NavController
) {
    val chatViewModel: ChatViewModel = viewModel()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground)
            .padding(16.dp)
    ) {

        Text(
            text = "Chat con el conductor",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        chatViewModel.chatState.messages.forEach {

                message ->

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(
                    containerColor = TaxiYellow
                )

            ) {

                Column(

                    modifier = Modifier.padding(
                        16.dp
                    )

                ) {

                    Text(

                        text =

                            if (
                                message.senderId ==
                                "USER001"
                            )

                                "Pasajero"

                            else

                                "Conductor"

                    )

                    Spacer(
                        modifier = Modifier.height(
                            4.dp
                        )
                    )

                    Text(
                        text = message.message
                    )

                }

            }

            Spacer(
                modifier = Modifier.height(
                    8.dp
                )
            )

        }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),

            value =
                chatViewModel.chatState.currentMessage,

            onValueChange = {

                chatViewModel.updateMessage(it)

            },

            label = {

                Text(
                    "Escribe un mensaje"
                )

            }

        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        TaxiButton(
            text = "Enviar"
        ) {

            chatViewModel.sendMessage()

        }

    }

}