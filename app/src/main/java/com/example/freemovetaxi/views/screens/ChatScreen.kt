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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val timeFormat = SimpleDateFormat("dd/MM HH:mm", Locale("es", "CO"))

@Composable
fun ChatScreen(navController: NavController) {

    val vm: ChatViewModel = viewModel()
    val listState = rememberLazyListState()

    LaunchedEffect(vm.messages.size) {
        if (vm.messages.isNotEmpty()) {
            listState.animateScrollToItem(vm.messages.lastIndex)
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
            text = if (vm.title.isBlank()) "Chat del viaje" else "Chat con ${vm.title}",
            style = MaterialTheme.typography.headlineSmall
        )

        if (!vm.canSend) {
            Text(
                text = "Viaje cerrado: solo lectura",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vm.messages, key = { it.id }) { message ->
                val isMine = message.senderId == vm.myUid

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isMine) Arrangement.End else Arrangement.Start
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
                                text = if (isMine) "Tú" else vm.title,
                                style = MaterialTheme.typography.labelSmall
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(message.text)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = timeFormat.format(Date(message.createdAt)),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }

        vm.error?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        if (vm.canSend) {
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = vm.currentMessage,
                    onValueChange = { vm.updateMessage(it) },
                    label = { Text("Escribe un mensaje") },
                    maxLines = 3
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { vm.sendMessage() },
                    enabled = vm.currentMessage.isNotBlank(),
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
}