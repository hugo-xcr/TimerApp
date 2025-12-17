package com.example.timerapp

import java.util.*

class DailyStatistics {
    private val sessions = mutableListOf<FocusSession>()
    private var distractions = 0

    val completedSessions: Int
        get() = sessions.count { it.completed }

    val totalFocusTime: Int
        get() = sessions.filter { it.completed }.sumOf { it.duration }

    val distractionsCount: Int
        get() = distractions

    val focusPercentage: Float
        get() {
            val totalTime = totalFocusTime * 60f
            val distractionTime = sessions.flatMap { it.distractions }.sumOf { it.duration }
            if (totalTime == 0f) return 0f
            return ((totalTime - distractionTime) / totalTime * 100).coerceIn(0f, 100f)
        }

    fun addSession(session: FocusSession) {
        sessions.add(session)
    }

    fun addDistraction() {
        distractions++
    }
}