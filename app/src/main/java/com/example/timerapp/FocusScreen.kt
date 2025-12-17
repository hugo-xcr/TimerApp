package com.example.timerapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusScreen(
    onStatsClick: () -> Unit
) {
    var timerState by remember { mutableStateOf("idle") }
    var remainingSeconds by remember { mutableLongStateOf(25 * 60L) }
    var selectedDuration by remember { mutableIntStateOf(25) }

    LaunchedEffect(key1 = timerState) {
        if (timerState == "running") {
            while (remainingSeconds > 0 && timerState == "running") {
                delay(1000)
                remainingSeconds--
            }
            if (remainingSeconds <= 0) {
                timerState = "completed"
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "ФОКУС ТАЙМЕР",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {
                    IconButton(onClick = onStatsClick) {
                        Text("📊")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Выберите время фокуса", style = MaterialTheme.typography.titleLarge)

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                FilterChip(
                    selected = selectedDuration == 25,
                    onClick = {
                        selectedDuration = 25
                        if (timerState == "idle") remainingSeconds = 25 * 60L
                    },
                    label = { Text("25 мин") }
                )
                FilterChip(
                    selected = selectedDuration == 50,
                    onClick = {
                        selectedDuration = 50
                        if (timerState == "idle") remainingSeconds = 50 * 60L
                    },
                    label = { Text("50 мин") }
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(280.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
            ) {
                val minutes = remainingSeconds / 60
                val seconds = remainingSeconds % 60

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = String.format("%02d:%02d", minutes, seconds),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "осталось",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                    )
                }
            }

            Text(
                text = when (timerState) {
                    "idle" -> "Готов начать фокус-сессию"
                    "running" -> "Фокусируйтесь!"
                    "paused" -> "Сессия на паузе"
                    "completed" -> "Отличная работа! 🎉"
                    else -> ""
                },
                style = MaterialTheme.typography.titleMedium
            )

            when (timerState) {
                "idle" -> {
                    Button(
                        onClick = {
                            timerState = "running"
                            remainingSeconds = selectedDuration * 60L
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("НАЧАТЬ ФОКУС")
                    }
                }
                "running" -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { timerState = "paused" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("ПАУЗА")
                        }
                        OutlinedButton(
                            onClick = {
                                timerState = "idle"
                                remainingSeconds = selectedDuration * 60L
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("ОТМЕНА")
                        }
                    }
                }
                "paused" -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { timerState = "running" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("ДАЛЬШЕ")
                        }
                        OutlinedButton(
                            onClick = {
                                timerState = "idle"
                                remainingSeconds = selectedDuration * 60L
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("ЗАВЕРШИТЬ")
                        }
                    }
                }
                "completed" -> {
                    Button(
                        onClick = {
                            timerState = "idle"
                            remainingSeconds = selectedDuration * 60L
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("НОВЫЙ СЕАНС")
                    }
                }
            }
        }
    }
}