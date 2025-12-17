package com.example.timerapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DistractionDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, Int) -> Unit
) {
    var reason by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var selectedReason by remember { mutableStateOf("") }

    val commonReasons = listOf(
        "Соцсети", "Телефон", "Коллеги", "Еда/питье", "Усталость", "Другое"
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Отвлечение", style = MaterialTheme.typography.titleLarge)

                Text("Выберите причину отвлечения:", style = MaterialTheme.typography.bodyMedium)

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        commonReasons.take(3).forEach { commonReason ->
                            FilterChip(
                                selected = selectedReason == commonReason,
                                onClick = {
                                    selectedReason = commonReason
                                    reason = commonReason
                                },
                                label = { Text(commonReason) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        commonReasons.drop(3).forEach { commonReason ->
                            FilterChip(
                                selected = selectedReason == commonReason,
                                onClick = {
                                    selectedReason = commonReason
                                    reason = commonReason
                                },
                                label = { Text(commonReason) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Причина отвлечения") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = duration,
                    onValueChange = { duration = it },
                    label = { Text("Длительность (секунд)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Отмена")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val durationInt = duration.toIntOrNull() ?: 30
                            onConfirm(if (reason.isBlank()) "Не указано" else reason, durationInt)
                        },
                        enabled = reason.isNotBlank() || selectedReason.isNotBlank()
                    ) {
                        Text("Записать")
                    }
                }
            }
        }
    }
}