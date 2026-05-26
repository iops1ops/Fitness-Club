package com.example.fitnessapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
@JvmSuppressWildcards // Добавили сюда! Теперь это применяется ко всем suspend методам в интерфейсе
interface SessionDao {
    @Query("SELECT * FROM fitness_sessions")
    fun getAllSessions(): Flow<List<SessionEntity>>

    @Query("SELECT * FROM fitness_sessions WHERE isBooked = 1")
    fun getBookedSessions(): Flow<List<SessionEntity>>

    @Update
    suspend fun updateSession(session: SessionEntity): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSessions(sessions: List<SessionEntity>): List<Long>

    @Query("SELECT COUNT(id) FROM fitness_sessions")
    fun getSessionsCount(): Flow<Int>
}