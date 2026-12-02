package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.viewmodels.ChatViewModel
import com.example.freemovetaxi.views.theme.TaxiBackground
import com.example.freemovetaxi.views.theme.TaxiBlack
import com.example.freemovetaxi.views.theme.TaxiYellow

// Debe coincidir con el senderId que usa ChatViewModel al enviar
private const val MY_SENDER_ID = "USER001"

@Composable
fun ChatScreen(
    navController: NavController
) {
    val chatViewModel: ChatViewModel = viewModel()
    val chatState = chatViewModel.chatState
    val listState = rememberLazyListState()

    LaunchedEffect(chatState.messages.size) {
        if (chatState.messages.isNotEmpty()) {
            listState.animateScrollToItem(chatState.messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground)
            .systemBarsPadding()
            .imePadding()
            .padding(16.dp)
    ) {

        TextButton(onClick = { navController.popBackStack() }) {
            Text("← Volver")
        }

        Text(
            text = "Chat con el conductor",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(chatState.messages) { message ->
                val isMine = message.senderId == MY_SENDER_ID

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        if (isMine) Arrangement.End else Arrangement.Start
                ) {
                    Card(
                        modifier = Modifier.widthIn(max = 280.dp),
                        colors = CardDefaults.cardColors(
                            containerColor =
                                if (isMine) TaxiYellow
                                else MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isMine) "Pasajero" else "Conductor",
                                style = MaterialTheme.typography.labelSmall
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(message.message)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                modifier = Modifier.weight(1f),
                value = chatState.currentMessage,
                onValueChange = { chatViewModel.updateMessage(it) },
                label = { Text("Escribe un mensaje") },
                maxLines = 3
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { chatViewModel.sendMessage() },
                enabled = chatState.currentMessage.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TaxiYellow,
                    contentColor = TaxiBlack
                )
            ) {
                Text("Enviar")
            }
        }
    }
}