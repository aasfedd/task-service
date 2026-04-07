package ru.chern.task.dto.input

data class CreateTaskRequest(
    val title: String,
    val description: String?
)
