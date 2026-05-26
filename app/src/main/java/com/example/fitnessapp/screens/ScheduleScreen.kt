package com.example.fitnessapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fitnessapp.data.SessionEntity
import com.example.fitnessapp.viewmodel.FitnessViewModel

@Composable
fun ScheduleScreen(viewModel: FitnessViewModel) {
    val sessions = viewModel.allSessions.collectAsState().value

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(sessions) { session ->
            SessionCard(session = session, onBookClick = { viewModel.toggleBooking(session) })
        }
    }
}

@Composable
fun SessionCard(session: SessionEntity, onBookClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = session.title, style = MaterialTheme.typography.titleLarge)
            Text(text = "Тренер: ${session.coach}")
            Text(text = "Время: ${session.time}")
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onBookClick) {
                Text(if (session.isBooked) "Отменить запись" else "Записаться")
            }
        }
    }
}