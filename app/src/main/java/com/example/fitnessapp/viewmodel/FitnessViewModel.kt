package com.example.fitnessapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessapp.data.AppDatabase
import com.example.fitnessapp.data.SessionEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first

class FitnessViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).sessionDao()

    val allSessions: StateFlow<List<SessionEntity>> = dao.getAllSessions()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val bookedSessions: StateFlow<List<SessionEntity>> = dao.getBookedSessions()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        // Предзаполнение базы данных при первом запуске
        viewModelScope.launch {
             // Убедись, что этот импорт добавлен в начале файла!

            // Берем первое значение из потока данных
            val count = dao.getSessionsCount().first()

            if (count == 0) {
                dao.insertSessions(
                    listOf(
                        SessionEntity(title = "Йога", coach = "Анна Смирнова", time = "10:00 - 11:30"),
                        SessionEntity(title = "Кроссфит", coach = "Иван Петров", time = "12:00 - 13:00"),
                        SessionEntity(title = "Пилатес", coach = "Елена Иванова", time = "14:00 - 15:00"),
                        SessionEntity(title = "Бокс", coach = "Дмитрий Волков", time = "18:00 - 19:30")
                    )
                )
            }
        }
    }

    fun toggleBooking(session: SessionEntity) {
        viewModelScope.launch {
            dao.updateSession(session.copy(isBooked = !session.isBooked))
        }
    }
}