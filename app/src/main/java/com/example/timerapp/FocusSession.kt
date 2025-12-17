package com.example.timerapp

data class FocusSession(
    val id: Int,
    val startTime: Long,
    val endTime: Long,
    val duration: Int,
    val distractions: List<Distraction> = emptyList(),
    val completed: Boolean = false
)

data class Distraction(
    val id: Int,
    val reason: String,
    val timestamp: Long,
    val duration: Int
)