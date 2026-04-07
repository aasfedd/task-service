package ru.chern.task.model

import java.time.LocalDateTime
import ru.chern.task.dto.TaskStatus

open class Task(
    val id: Long,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)