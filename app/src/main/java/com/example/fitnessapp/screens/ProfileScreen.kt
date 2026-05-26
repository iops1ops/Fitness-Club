package com.example.fitnessapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fitnessapp.viewmodel.FitnessViewModel

@Composable
fun ProfileScreen(viewModel: FitnessViewModel) {
    val bookedSessions = viewModel.bookedSessions.collectAsState().value

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Ваши записи:", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        if (bookedSessions.isEmpty()) {
            Text("Вы пока никуда не записались.")
        } else {
            LazyColumn {
                items(bookedSessions) { session ->
                    SessionCard(session = session, onBookClick = { viewModel.toggleBooking(session) })
                }
            }
        }
    }
}